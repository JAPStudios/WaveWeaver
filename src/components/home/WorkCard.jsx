import { Link } from "@tanstack/react-router";
import WorkCover from "@/components/home/WorkCover";

export default function WorkCard({ work }) {
  return (
    <Link
      to="/read/$workId"
      params={{ workId: work.id }}
      className="group block w-[124px] shrink-0 sm:w-[156px]"
    >
      <div className="aspect-[2/3] overflow-hidden rounded-md ring-1 ring-white/10 transition duration-200 group-hover:ring-white/40 group-hover:brightness-110">
        <WorkCover work={work} className="h-full w-full" />
      </div>
      <p className="mt-2 truncate text-[13px] text-[#e3e3e3] group-hover:text-white">{work.title}</p>
      <p className="truncate text-[11px] text-[#9aa0a6]">{work.author}</p>
    </Link>
  );
}