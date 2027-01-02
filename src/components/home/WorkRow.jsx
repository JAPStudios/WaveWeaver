import { useRef } from "react";
import { ChevronLeft, ChevronRight } from "lucide-react";
import WorkCard from "@/components/home/WorkCard";

const arrowClass =
  "absolute top-[34%] z-10 hidden h-10 w-10 -translate-y-1/2 place-items-center rounded-full bg-black/70 text-white opacity-0 transition hover:bg-black/90 focus-visible:opacity-100 group-hover:opacity-100 sm:grid";

export default function WorkRow({ label, works }) {
  const scroller = useRef(null);

  const scrollBy = (direction) => {
    const el = scroller.current;
    if (!el) return;
    el.scrollBy({ left: direction * el.clientWidth * 0.8, behavior: "smooth" });
  };

  return (
    <section className="group relative">
      <h2 className="px-4 text-[17px] font-medium text-[#e3e3e3] sm:px-10">{label}</h2>
      <div className="relative mt-3">
        <button
          type="button"
          aria-label={`Scroll ${label} back`}
          onClick={() => scrollBy(-1)}
          className={`${arrowClass} left-2`}
        >
          <ChevronLeft className="h-5 w-5" />
        </button>
        <div
          ref={scroller}
          className="no-scrollbar flex gap-3 overflow-x-auto scroll-smooth px-4 pb-2 sm:gap-4 sm:px-10"
        >
          {works.map((work) => (
            <WorkCard key={work.id} work={work} />
          ))}
        </div>
        <button
          type="button"
          aria-label={`Scroll ${label} forward`}
          onClick={() => scrollBy(1)}
          className={`${arrowClass} right-2`}
        >
          <ChevronRight className="h-5 w-5" />
        </button>
      </div>
    </section>
  );
}