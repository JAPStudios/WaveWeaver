const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";
const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function validStoryPayload(userId, overrides = {}) {
  const past = new Date(Date.now() - 5000);
  return {
    userId,
    title: "Midnight Harbor",
    content: "<p>A quiet fog rolled across the bay.</p>",
    template: "story",
    wordCount: 7,
    starred: false,
    description: "A gothic tale by the sea.",
    language: "English",
    storyType: "Short Story",
    tags: "gothic, sea",
    copyright: "All Rights Reserved",
    mature: false,
    completed: false,
    published: false,
    authorName: "Alice",
    coverUrl: "",
    parts: [{ title: "Chapter 1", updatedAt: "2027-01-01T00:00:00" }],
    lastOpened: past,
    createdAt: past,
    updatedAt: past,
    ...overrides,
  };
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) await testEnv.cleanup();
});

beforeEach(async () => {
  if (testEnv) await testEnv.clearFirestore();
});

test("Public reader: can read published stories, cannot read drafts or write", async () => {
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    const db = ctx.firestore();
    await db.collection("stories").doc("pub_1").set(validStoryPayload(ALICE_UID, { published: true }));
    await db.collection("stories").doc("draft_1").set(validStoryPayload(ALICE_UID, { published: false }));
  });

  const anon = testEnv.unauthenticatedContext().firestore();
  await assertSucceeds(anon.collection("stories").doc("pub_1").get());
  await assertSucceeds(anon.collection("stories").where("published", "==", true).get());
  await assertFails(anon.collection("stories").doc("draft_1").get());
  await assertFails(anon.collection("stories").get());
  await assertFails(anon.collection("stories").doc("new_1").set(validStoryPayload(ALICE_UID)));
});

test("Owner: can create, update content, star, publish, and delete own story", async () => {
  const alice = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertSucceeds(alice.collection("stories").doc("s_1").set(validStoryPayload(ALICE_UID)));
  await assertSucceeds(
    alice.collection("stories").doc("s_1").update({
      title: "Midnight Harbor Revised",
      content: "<p>Revised text</p>",
      wordCount: 2,
      updatedAt: new Date(Date.now() - 1000),
    })
  );
  await assertSucceeds(
    alice.collection("stories").doc("s_1").update({
      starred: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );
  await assertSucceeds(
    alice.collection("stories").doc("s_1").update({
      published: true,
      authorName: "Alice Writer",
      coverUrl: "https://example.com/cover.jpg",
      updatedAt: new Date(Date.now() - 1000),
    })
  );
  await assertSucceeds(alice.collection("stories").where("userId", "==", ALICE_UID).get());
  await assertSucceeds(alice.collection("stories").doc("s_1").delete());
});

test("Security bounds: blocks cross-user draft reads/writes, @DocumentId id key, bad cover URL, future timestamps", async () => {
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    await ctx.firestore().collection("stories").doc("bob_draft").set(validStoryPayload(BOB_UID));
  });

  const alice = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(alice.collection("stories").doc("bob_draft").get());
  await assertFails(alice.collection("stories").doc("bob_draft").update({ title: "Hijacked", updatedAt: new Date(Date.now() - 1000) }));
  await assertFails(alice.collection("stories").doc("bob_draft").delete());
  await assertFails(alice.collection("stories").doc("extra_id").set({ ...validStoryPayload(ALICE_UID), id: "extra_id" }));
  await assertFails(alice.collection("stories").doc("bad_cover").set(validStoryPayload(ALICE_UID, { coverUrl: "file:///local/cover.jpg" })));
  await assertFails(alice.collection("stories").doc("future_ts").set(validStoryPayload(ALICE_UID, { createdAt: new Date(Date.now() + 60000) })));
});
