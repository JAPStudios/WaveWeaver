import { Switch } from "@/components/ui/switch";

const switchClass =
  "data-[state=checked]:bg-[#8ab4f8] data-[state=unchecked]:bg-[#5f6368] [&>span]:bg-[#e3e3e3]";

export default function StoryToggles({ form, onChange }) {
  return (
    <div className="divide-y divide-[#2f3033] border-t border-[#2f3033]">
      <div className="flex items-start justify-between gap-4 py-4">
        <div className="min-w-0">
          <p className="text-[13px] font-medium text-[#e3e3e3]">Mature</p>
          <p className="mt-1 text-xs leading-relaxed text-[#9aa0a6]">
            Your story is appropriate for all audiences. The WaveWeaver community has the ability to
            rate your story Mature. For more info, check the Content Guidelines under Settings.
          </p>
        </div>
        <Switch
          checked={!!form.mature}
          onCheckedChange={(checked) => onChange("mature", checked)}
          aria-label="Mature"
          className={`mt-1 shrink-0 ${switchClass}`}
        />
      </div>

      <div className="flex items-center justify-between gap-4 py-4">
        <p className="text-[13px] font-medium text-[#e3e3e3]">Completed Story</p>
        <Switch
          checked={!!form.completed}
          onCheckedChange={(checked) => onChange("completed", checked)}
          aria-label="Completed Story"
          className={`shrink-0 ${switchClass}`}
        />
      </div>

      <div className="flex items-start justify-between gap-4 py-4">
        <div className="min-w-0">
          <p className="text-[13px] font-medium text-[#e3e3e3]">Published</p>
          <p className="mt-1 text-xs leading-relaxed text-[#9aa0a6]">
            Your story appears on the WaveWeaver home page for anyone to read.
          </p>
        </div>
        <Switch
          checked={!!form.published}
          onCheckedChange={(checked) => onChange("published", checked)}
          aria-label="Published"
          className={`mt-1 shrink-0 ${switchClass}`}
        />
      </div>
    </div>
  );
}