import { useEffect, useState } from "react";
import { useNavigate } from "@tanstack/react-router";
import { toast } from "sonner";
import { base44 } from "@/api/base44Client";
import { useAuth } from "@/lib/AuthContext";
import StoryInfoHeader from "@/components/story/StoryInfoHeader";
import StoryCover from "@/components/story/StoryCover";
import StoryFields from "@/components/story/StoryFields";
import StoryToggles from "@/components/story/StoryToggles";
import StoryContents from "@/components/story/StoryContents";

const newPart = () => ({ title: "Untitled Story Part", updated_at: new Date().toISOString() });

const emptyForm = () => ({
  title: "",
  description: "",
  language: "English",
  story_type: "",
  tags: "",
  copyright: "All Rights Reserved",
  mature: false,
  completed: false,
  published: false,
  cover_url: "",
  parts: [newPart()],
});

export default function StoryInfoScreen({ docId }) {
  const navigate = useNavigate();
  const { user, navigateToLogin } = useAuth();
  const [storyId, setStoryId] = useState(docId || null);
  const [form, setForm] = useState(emptyForm);
  const [loading, setLoading] = useState(!!docId);
  const [saving, setSaving] = useState(false);
  const [error, setError] = useState("");

  useEffect(() => {
    if (!docId) return;
    let active = true;
    (async () => {
      try {
        const doc = await base44.entities.Document.get(docId);
        if (!active) return;
        setForm({
          title: doc.title || "",
          description: doc.description || "",
          language: doc.language || "English",
          story_type: doc.story_type || "",
          tags: doc.tags || "",
          copyright: doc.copyright || "All Rights Reserved",
          mature: !!doc.mature,
          completed: !!doc.completed,
          published: !!doc.published,
          cover_url: doc.cover_url || "",
          parts: Array.isArray(doc.parts) && doc.parts.length ? doc.parts : [newPart()],
        });
      } catch {
        if (active) setError("This story could not be loaded.");
      } finally {
        if (active) setLoading(false);
      }
    })();
    return () => {
      active = false;
    };
  }, [docId]);

  const setField = (field, value) => {
    setForm((prev) => ({ ...prev, [field]: value }));
    setError("");
  };

  const addPart = () => {
    setForm((prev) => ({ ...prev, parts: [...prev.parts, newPart()] }));
  };

  const renamePart = (index, title) => {
    setForm((prev) => ({
      ...prev,
      parts: prev.parts.map((part, i) => (i === index ? { ...part, title } : part)),
    }));
  };

  const removePart = (index) => {
    setForm((prev) => ({ ...prev, parts: prev.parts.filter((_, i) => i !== index) }));
  };

  const handleSave = async () => {
    if (!user) {
      setError("Sign in to save your story.");
      return;
    }
    const title = form.title.trim();
    if (!title) {
      setError("Give your story a title before saving.");
      return;
    }
    setSaving(true);
    setError("");
    const payload = {
      ...form,
      title,
      author_name: form.published ? user.full_name || user.email || "" : undefined,
    };
    try {
      if (storyId) {
        await base44.entities.Document.update(storyId, payload);
      } else {
        const created = await base44.entities.Document.create({
          ...payload,
          template: "story",
          last_opened: new Date().toISOString(),
        });
        setStoryId(created.id);
      }
      toast.success("Story info saved");
    } catch {
      setError("Could not save your story info. Please try again.");
    } finally {
      setSaving(false);
    }
  };

  const handleDelete = async () => {
    if (!storyId) return;
    try {
      await base44.entities.Document.delete(storyId);
      toast.success("Story deleted");
      navigate({ to: "/library" });
    } catch {
      setError("Could not delete this story. Please try again.");
    }
  };

  if (loading) {
    return (
      <div className="min-h-screen bg-[#131314]">
        <StoryInfoHeader saving={false} hasStory={false} onBack={() => navigate({ to: "/library" })} />
        <div className="mx-auto w-full max-w-[720px] px-4">
          {[0, 1, 2, 3, 4].map((i) => (
            <div key={i} className="mb-4 h-12 animate-pulse rounded-md bg-[#1e1f20]" />
          ))}
        </div>
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-[#131314] text-[#e3e3e3]">
      <StoryInfoHeader
        saving={saving}
        hasStory={!!storyId}
        onBack={() => navigate({ to: "/library" })}
        onSave={handleSave}
        onAddPart={addPart}
        onOpenEditor={() => storyId && navigate({ to: "/doc/$docId", params: { docId: storyId } })}
        onDelete={handleDelete}
      />

      <main className="mx-auto w-full max-w-[720px] px-4 pb-24">
        <StoryCover value={form.cover_url} onChange={(url) => setField("cover_url", url)} />
        <StoryFields form={form} onChange={setField} />
        <StoryToggles form={form} onChange={setField} />
        <StoryContents
          parts={form.parts}
          onAdd={addPart}
          onRename={renamePart}
          onRemove={removePart}
        />

        {error && (
          <div role="alert" className="mt-4 flex flex-wrap items-center gap-3 text-sm text-[#f28b82]">
            <span>{error}</span>
            {!user && (
              <button
                type="button"
                onClick={() => navigateToLogin()}
                className="rounded-full bg-[#8ab4f8] px-3 py-1 text-xs font-medium text-[#062e6f] transition hover:bg-[#a8c7fa]">
                Sign in
              </button>
            )}
          </div>
        )}
      </main>
    </div>
  );
}