import { useQuery } from "@tanstack/react-query";
import { Link } from "@tanstack/react-router";
import { ArrowLeft } from "lucide-react";
import { base44 } from "@/api/base44Client";
import { CLASSIC_BY_ID } from "@/lib/literature";
import WorkCover from "@/components/home/WorkCover";

function Shell({ children }) {
  return <div className="min-h-screen bg-[#0b0b0d] text-[#e3e3e3]">{children}</div>;
}

function BackLink() {
  return (
    <Link
      to="/"
      className="inline-flex items-center gap-1.5 rounded-full px-3 py-1.5 text-sm text-[#c4c7c5] transition hover:bg-white/10 hover:text-white"
    >
      <ArrowLeft className="h-4 w-4" />
      Home
    </Link>
  );
}

function ClassicWork({ work }) {
  return (
    <Shell>
      <header className="sticky top-0 z-20 border-b border-white/10 bg-[#0b0b0d]/90 backdrop-blur">
        <div className="flex h-14 items-center px-4 sm:px-10">
          <BackLink />
        </div>
      </header>
      <main className="mx-auto w-full max-w-[860px] px-4 pb-20 pt-8 sm:px-10">
        <div className="flex flex-col gap-6 sm:flex-row sm:gap-8">
          <WorkCover work={work} className="aspect-[2/3] w-40 shrink-0 rounded-lg ring-1 ring-white/10 sm:w-56" />
          <div className="min-w-0">
            <h1 className="font-serif text-3xl font-semibold leading-tight text-white sm:text-4xl">
              {work.title}
            </h1>
            <p className="mt-2 text-sm text-[#9aa0a6]">
              {work.author} · {work.year}
            </p>
            <div className="mt-3 flex flex-wrap gap-2">
              {work.genres.map((genre) => (
                <span
                  key={genre}
                  className="rounded-full border border-white/15 px-2.5 py-0.5 text-xs text-[#c4c7c5]"
                >
                  {genre}
                </span>
              ))}
            </div>
            <p className="mt-4 text-[15px] leading-relaxed text-[#d6d8da]">{work.blurb}</p>
            <p className="mt-4 text-xs text-[#9aa0a6]">Public domain classic</p>
            <Link
              to="/story"
              className="mt-6 inline-flex items-center rounded-md bg-white px-5 py-2.5 text-sm font-semibold text-[#111] transition hover:bg-white/85"
            >
              Write your own story
            </Link>
          </div>
        </div>
      </main>
    </Shell>
  );
}

function AppStory({ storyId }) {
  const story = useQuery({
    queryKey: ["published-story", storyId],
    queryFn: () => base44.entities.Document.get(storyId),
    retry: false,
  });

  if (story.isPending) {
    return (
      <Shell>
        <div className="mx-auto max-w-[860px] space-y-4 px-4 pt-10 sm:px-10">
          <div className="h-8 w-1/2 animate-pulse rounded bg-white/10" />
          <div className="h-48 animate-pulse rounded bg-white/10" />
        </div>
      </Shell>
    );
  }

  if (story.isError || !story.data) {
    return (
      <Shell>
        <div className="mx-auto max-w-[860px] px-4 pt-10 sm:px-10">
          <BackLink />
          <p className="mt-6 text-[#9aa0a6]">This story is not available.</p>
        </div>
      </Shell>
    );
  }

  const doc = story.data;
  const work = {
    title: doc.title || "Untitled story",
    author: doc.author_name || "WaveWeaver author",
    coverUrl: doc.cover_url || "",
    palette: ["#2f3a4a", "#0e1116"],
  };
  const parts = Array.isArray(doc.parts) ? doc.parts : [];

  return (
    <Shell>
      <header className="sticky top-0 z-20 border-b border-white/10 bg-[#0b0b0d]/90 backdrop-blur">
        <div className="flex h-14 items-center px-4 sm:px-10">
          <BackLink />
        </div>
      </header>
      <main className="mx-auto w-full max-w-[860px] px-4 pb-20 pt-8 sm:px-10">
        <div className="flex flex-col gap-6 sm:flex-row sm:gap-8">
          <WorkCover work={work} className="aspect-[2/3] w-40 shrink-0 rounded-lg ring-1 ring-white/10 sm:w-56" />
          <div className="min-w-0">
            <h1 className="font-serif text-3xl font-semibold leading-tight text-white sm:text-4xl">
              {work.title}
            </h1>
            <p className="mt-2 text-sm text-[#9aa0a6]">by {work.author}</p>
            <div className="mt-3 flex flex-wrap gap-2">
              {doc.story_type && (
                <span className="rounded-full border border-white/15 px-2.5 py-0.5 text-xs text-[#c4c7c5]">
                  {doc.story_type}
                </span>
              )}
              {doc.completed && (
                <span className="rounded-full border border-white/15 px-2.5 py-0.5 text-xs text-[#c4c7c5]">
                  Completed
                </span>
              )}
            </div>
            {doc.description && (
              <p className="mt-4 text-[15px] leading-relaxed text-[#d6d8da]">{doc.description}</p>
            )}
            {parts.length > 0 && (
              <ul className="mt-4 space-y-1 text-sm text-[#c4c7c5]">
                {parts.map((part, i) => (
                  <li key={i}>{part.title || `Part ${i + 1}`}</li>
                ))}
              </ul>
            )}
          </div>
        </div>

        {doc.content ? (
          <article
            className="doc-editor mt-10 max-w-none text-[16px] leading-[1.7] text-[#e3e3e3]"
            dangerouslySetInnerHTML={{ __html: doc.content }}
          />
        ) : (
          <p className="mt-10 text-sm text-[#9aa0a6]">This story has no text yet.</p>
        )}
      </main>
    </Shell>
  );
}

export default function WorkDetail({ workId }) {
  const classic = CLASSIC_BY_ID[workId];
  return classic ? <ClassicWork work={classic} /> : <AppStory storyId={workId} />;
}