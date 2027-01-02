import { Link } from "@tanstack/react-router";
import { BookOpen } from "lucide-react";

export default function HeroBillboard({ work }) {
  const [from, to] = work.palette || ["#33343a", "#141416"];

  return (
    <section
      className="relative overflow-hidden"
      style={{ background: `linear-gradient(115deg, ${from} 0%, ${to} 70%, #0b0b0d 100%)` }}
    >
      <div className="relative z-10 flex min-h-[280px] flex-col justify-end gap-3 px-4 pb-8 pt-14 sm:min-h-[340px] sm:px-10 sm:pb-10">
        <p className="text-[11px] uppercase tracking-[0.2em] text-white/70">Featured</p>
        <h1 className="max-w-xl font-serif text-3xl font-semibold leading-tight text-white sm:text-5xl">
          {work.title}
        </h1>
        <p className="text-sm text-white/75">
          {work.author} · {work.year} · {work.genres.join(", ")}
        </p>
        <p className="max-w-lg text-sm leading-relaxed text-white/85 sm:text-base">{work.blurb}</p>
        <div className="mt-2 flex flex-wrap gap-3">
          <Link
            to="/read/$workId"
            params={{ workId: work.id }}
            className="inline-flex items-center gap-2 rounded-md bg-white px-5 py-2.5 text-sm font-semibold text-[#111] transition hover:bg-white/85"
          >
            <BookOpen className="h-4 w-4" />
            Read
          </Link>
          <Link
            to="/story"
            className="inline-flex items-center rounded-md bg-white/15 px-5 py-2.5 text-sm font-medium text-white transition hover:bg-white/25"
          >
            Publish your story
          </Link>
        </div>
      </div>
      <div className="pointer-events-none absolute inset-0 bg-gradient-to-t from-[#0b0b0d] via-transparent to-transparent" />
    </section>
  );
}