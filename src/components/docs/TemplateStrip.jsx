import { FileText, Plus } from "lucide-react";
import { TEMPLATES } from "@/lib/templates";

function BlankPreview() {
    return (
        <div className="flex h-full items-center justify-center bg-[#1e1f20]">
            <div className="grid h-14 w-14 place-items-center rounded-full bg-[#282a2c] ring-1 ring-[#3c4043] transition group-hover:bg-[#3c4043]">
                <Plus className="h-7 w-7 text-[#8ab4f8]" />
            </div>
        </div>);

}

function TemplatePreview({ template }) {
    return (
        <div className="h-full bg-[#1e1f20] p-3">
            <div className="mx-auto flex h-full w-full flex-col gap-2 rounded-sm bg-[#282a2c] p-3 hidden">
                <div className="h-2 w-2/3 rounded-full bg-[#8ab4f8]/80" />
                {template.lines.map((width, i) =>
                    <div key={i} className="h-1 rounded-full bg-[#5f6368]" style={{ width: `${width}%` }} />
                )}
            </div>
        </div>);

}

export default function TemplateStrip({ onCreate }) {
    return (
        <div className="-mx-4 flex gap-4 overflow-x-auto px-4 pb-3 sm:mx-0 sm:px-0 hidden">
            {TEMPLATES.map((template) =>
                <button
                    key={template.id}
                    type="button"
                    onClick={() => onCreate(template)}
                    aria-label={`Create ${template.label}`}
                    className="group w-[150px] shrink-0 text-left">

                    <div className="h-[196px] overflow-hidden rounded-lg border border-[#3c4043] bg-[#1e1f20] transition group-hover:border-[#8ab4f8] group-hover:shadow-[0_4px_14px_rgba(0,0,0,0.5)] group-focus-visible:border-[#8ab4f8]">
                        {template.id === "blank" ? <BlankPreview /> : <TemplatePreview template={template} />}
                    </div>
                    <div className="mt-2.5 flex items-center gap-2">
                        <FileText className="h-4 w-4 shrink-0 text-[#8ab4f8]" />
                        <span className="truncate text-[13px] text-[#e3e3e3]">{template.label}</span>
                    </div>
                </button>
            )}
        </div>);

}