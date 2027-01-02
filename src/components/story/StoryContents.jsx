import { format } from "date-fns";
import { Plus, Settings, Trash2 } from "lucide-react";

function partSubtitle(updatedAt) {
  if (!updatedAt) return "Draft";
  const date = new Date(updatedAt);
  if (Number.isNaN(date.getTime())) return "Draft";
  const today = new Date();
  const sameDay = date.toDateString() === today.toDateString();
  return `Draft - updated ${sameDay ? "Today" : format(date, "MMM d, yyyy")}`;
}

export default function StoryContents({ parts, onAdd, onRename, onRemove }) {
  return (
    <section className="border-t border-[#2f3033] pt-4">
      <div className="flex items-center justify-between">
        <h2 className="text-[13px] font-medium text-[#e3e3e3]">Table of Contents</h2>
        <button
          type="button"
          aria-label="Table of contents settings"
          className="rounded-full p-1.5 text-[#9aa0a6] transition hover:bg-white/10 hover:text-[#8ab4f8]">
          <Settings className="h-4 w-4" />
        </button>
      </div>

      <ul className="mt-3 space-y-1">
        {parts.map((part, index) => (
          <li key={index} className="flex items-center gap-2 py-2">
            <div className="min-w-0 flex-1">
              <input
                value={part.title || ""}
                onChange={(e) => onRename(index, e.target.value)}
                aria-label="Part title"
                className="w-full bg-transparent text-[15px] text-[#e3e3e3] outline-none placeholder:text-[#9aa0a6]"
              />
              <p className="mt-0.5 text-xs text-[#9aa0a6]">{partSubtitle(part.updated_at)}</p>
            </div>
            <button
              type="button"
              onClick={() => onRemove(index)}
              aria-label={`Remove ${part.title || "part"}`}
              className="rounded-full p-1.5 text-[#9aa0a6] transition hover:bg-white/10 hover:text-[#f28b82]">
              <Trash2 className="h-4 w-4" />
            </button>
          </li>
        ))}
      </ul>

      <button
        type="button"
        onClick={onAdd}
        className="mt-3 flex w-full flex-col items-center gap-1 rounded-lg border border-dashed border-[#3c4043] py-4 text-[#9aa0a6] transition hover:border-[#8ab4f8] hover:text-[#8ab4f8]">
        <Plus className="h-5 w-5" />
        <span className="text-xs font-medium tracking-wide">ADD NEW PART</span>
      </button>
    </section>
  );
}