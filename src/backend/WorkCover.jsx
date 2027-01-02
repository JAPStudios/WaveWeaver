import { Image } from "@/components/ui/image";

// Typographic cover used for every work: an author-chosen cover image when present,
// otherwise a gradient palette with the title set in serif.
export default function WorkCover({ work, className = "" }) {
  const [from, to] = work.palette || ["#33343a", "#141416"];

  if (work.coverUrl) {
    return (
      <div
        className={`relative overflow-hidden ${className}`}
        style={{ background: `linear-gradient(160deg, ${from}, ${to})` }}
      >
        <Image src={work.coverUrl} alt="" className="h-full w-full object-cover" />
      </div>
    );
  }

  return (
    <div
      className={`relative flex flex-col justify-between overflow-hidden p-3 ${className}`}
      style={{ background: `linear-gradient(160deg, ${from}, ${to})` }}
    >
      <div className="h-px w-8 bg-white/40" />
      <div className="min-h-0">
        <p className="line-clamp-4 font-serif text-[15px] font-semibold leading-tight text-white">
          {work.title}
        </p>
        <p className="mt-1.5 line-clamp-1 text-[10px] uppercase tracking-[0.14em] text-white/65">
          {work.author}
        </p>
      </div>
    </div>
  );
}