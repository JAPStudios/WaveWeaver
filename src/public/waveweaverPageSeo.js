import { seo } from "@wix/site-seo";

const PAGE_SEO = Object.freeze({
  joa79: {
    title: "Adventure | WaveWeaver",
    description: "Discover adventure fiction, journeys, quests and high-stakes stories from WaveWeaver authors.",
  },
  vhucm: {
    title: "Contemporary Literature | WaveWeaver",
    description: "Read contemporary fiction and narratives exploring modern life, relationships and society.",
  },
  ub1gk: {
    title: "Create a New Story | WaveWeaver",
    description: "Write and prepare original narratives for publication on WaveWeaver, a free online publishing platform.",
  },
  v6oxn: {
    title: "Diverse Literature | WaveWeaver",
    description: "Explore fiction and nonfiction across voices, perspectives, identities and experiences.",
  },
  kiw8q: {
    title: "Editor's Picks | WaveWeaver",
    description: "Discover literary works and narratives selected for readers by WaveWeaver.",
  },
  mqz6e: {
    title: "Fanfiction | WaveWeaver",
    description: "Explore fan-created narratives inspired by existing fictional worlds and characters. Rights and permissions vary by work.",
  },
  morwp: {
    title: "Fantasy | WaveWeaver",
    description: "Read fantasy stories featuring imagined worlds, magic, mythical beings and extraordinary adventures.",
  },
  dcivn: {
    title: "Historical Fiction | WaveWeaver",
    description: "Explore fictional narratives set in historical periods and inspired by real events and eras.",
  },
  fog02: {
    title: "Home | WaveWeaver",
    description: "WaveWeaver is a free online publishing platform where authors publish narratives and readers discover new work.",
  },
  ne2cw: {
    title: "Horror | WaveWeaver",
    description: "Discover horror fiction, supernatural stories, suspense and unsettling narratives.",
  },
  q7bgl: {
    title: "Humour | WaveWeaver",
    description: "Read humorous fiction, comedy, satire and lighthearted stories from WaveWeaver authors.",
  },
  p4tcx: {
    title: "LGBTQ+ Literature | WaveWeaver",
    description: "Discover stories exploring LGBTQ+ identities, relationships and experiences.",
  },
  o5h6u: {
    title: "My Stories | WaveWeaver",
    description: "Manage writing and published works on WaveWeaver.",
  },
  wjkfa: {
    title: "Mystery | WaveWeaver",
    description: "Explore mystery fiction, investigations, puzzles and stories built around unanswered questions.",
  },
  dvv5q: {
    title: "New Adult Fiction | WaveWeaver",
    description: "Discover fiction about emerging adulthood, independence, relationships and life transitions.",
  },
  gebj1: {
    title: "Nonfiction | WaveWeaver",
    description: "Read nonfiction, essays, memoirs, journals and informative writing from WaveWeaver authors.",
  },
  v5ic6: {
    title: "Paranormal | WaveWeaver",
    description: "Explore paranormal fiction featuring supernatural phenomena, unexplained events and otherworldly encounters.",
  },
  i4b8k: {
    title: "Poetry | WaveWeaver",
    description: "Read poetry across forms, styles and subjects from WaveWeaver authors.",
  },
  kn35r: {
    title: "Romance | WaveWeaver",
    description: "Discover romance fiction exploring relationships, attraction and emotional connection.",
  },
  kpdt5: {
    title: "Science Fiction | WaveWeaver",
    description: "Explore science fiction about technology, space, speculative futures and imagined possibilities.",
  },
  mwcjn: {
    title: "Short Stories | WaveWeaver",
    description: "Read short fiction and standalone narratives from WaveWeaver authors.",
  },
  tgcd8: {
    title: "Teen Fiction | WaveWeaver",
    description: "Discover teen fiction about adolescence, friendship, identity and growing up.",
  },
  eoxmi: {
    title: "The Splashers | WaveWeaver",
    description: "Explore The Splashers on WaveWeaver, a free online platform for writing, publishing and discovering narratives.",
  },
  rjqbx: {
    title: "Thriller | WaveWeaver",
    description: "Discover thriller fiction featuring suspense, danger, investigation and high-stakes conflict.",
  },
  dl0h1: {
    title: "WaveWeaver Originals | WaveWeaver",
    description: "Read original narratives created for WaveWeaver by independent authors.",
  },
  oldi3: {
    title: "Werewolf Fiction | WaveWeaver",
    description: "Explore werewolf fiction and supernatural stories featuring shapeshifters and wolf mythology.",
  },
});

export async function applyWaveWeaverPageSeo(pageId) {
  const page = PAGE_SEO[pageId];
  if (!page) return false;

  try {
    await Promise.all([
      seo.setTitle(page.title),
      seo.setMetaTags([{ name: "description", content: page.description }]),
    ]);
    return true;
  } catch (error) {
    console.error("WaveWeaver page SEO update failed:", pageId, error);
    return false;
  }
}