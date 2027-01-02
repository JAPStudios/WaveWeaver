import { ArrowLeft, MoreVertical, Plus } from "lucide-react";
import { Button } from "@/components/ui/button";
import DocsLogo from "@/components/docs/DocsLogo";
import {
  DropdownMenu,
  DropdownMenuContent,
  DropdownMenuItem,
  DropdownMenuSeparator,
  DropdownMenuTrigger,
} from "@/components/ui/dropdown-menu";

const iconButton =
  "rounded-full text-[#e3e3e3] hover:bg-white/10 hover:text-white";

export default function StoryInfoHeader({
  saving,
  hasStory,
  onBack,
  onSave,
  onAddPart,
  onOpenEditor,
  onDelete,
}) {
  return (
    <header className="sticky top-0 z-20 grid h-14 grid-cols-[1fr_auto_1fr] items-center gap-2 border-b border-[#3c4043] bg-[#1e1f20] px-2">
      <div className="flex min-w-0 items-center">
        <Button
          variant="ghost"
          size="icon"
          onClick={onBack}
          aria-label="Go back"
          className={iconButton}>
          <ArrowLeft className="h-5 w-5" />
        </Button>
        <DocsLogo className="hidden h-6 w-6 sm:block" />
      </div>
      <h1 className="truncate text-center text-[17px] font-medium text-[#e3e3e3]">Add Story Info</h1>

      <div className="flex shrink-0 items-center justify-end gap-1">
        <button
          type="button"
          onClick={onSave}
          disabled={saving}
          className="rounded-full bg-[#8ab4f8] px-4 py-1.5 text-sm font-medium text-[#062e6f] transition hover:bg-[#a8c7fa] disabled:opacity-60">
          {saving ? "Saving…" : "Save"}
        </button>
        <Button
          variant="ghost"
          size="icon"
          onClick={onAddPart}
          aria-label="Add new part"
          className={iconButton}>
          <Plus className="h-5 w-5" />
        </Button>
        <DropdownMenu>
          <DropdownMenuTrigger asChild>
            <Button variant="ghost" size="icon" aria-label="More options" className={iconButton}>
              <MoreVertical className="h-5 w-5" />
            </Button>
          </DropdownMenuTrigger>
          <DropdownMenuContent align="end" className="border-[#3c4043] bg-[#282a2c] text-[#e3e3e3]">
            <DropdownMenuItem
              onClick={onOpenEditor}
              disabled={!hasStory}
              className="focus:bg-white/10 focus:text-white">
              Open story editor
            </DropdownMenuItem>
            <DropdownMenuSeparator className="bg-[#3c4043]" />
            <DropdownMenuItem
              onClick={onDelete}
              disabled={!hasStory}
              className="text-[#f28b82] focus:bg-white/10 focus:text-[#f28b82]">
              Delete story
            </DropdownMenuItem>
          </DropdownMenuContent>
        </DropdownMenu>
      </div>
    </header>
  );
}