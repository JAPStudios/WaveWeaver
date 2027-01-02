import { useState } from "react";
import { Plus, X } from "lucide-react";
import { Dialog, DialogContent, DialogFooter, DialogHeader, DialogTitle } from "@/components/ui/dialog";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Image } from "@/components/ui/image";

export default function StoryCover({ value, onChange }) {
  const [open, setOpen] = useState(false);
  const [draft, setDraft] = useState("");

  const openDialog = () => {
    setDraft(value || "");
    setOpen(true);
  };

  const apply = () => {
    onChange(draft.trim());
    setOpen(false);
  };

  return (
    <div className="flex items-center gap-4 py-5">
      <button
        type="button"
        onClick={openDialog}
        aria-label="Add a cover"
        className="relative flex h-[84px] w-[84px] shrink-0 items-center justify-center overflow-hidden rounded-md border border-[#3c4043] bg-[#1e1f20] text-[#9aa0a6] transition hover:border-[#8ab4f8] hover:text-[#8ab4f8]">
        {value ? (
          <Image src={value} alt="Story cover" className="h-full w-full" fittingType="fill" />
        ) : (
          <Plus className="h-6 w-6" />
        )}
      </button>

      <div className="min-w-0">
        <button
          type="button"
          onClick={openDialog}
          className="text-left text-[15px] text-[#e3e3e3] transition hover:text-[#8ab4f8]">
          {value ? "Change cover" : "Add a cover"}
        </button>
        {value ? (
          <button
            type="button"
            onClick={() => onChange("")}
            className="mt-1 flex items-center gap-1 text-xs text-[#9aa0a6] transition hover:text-[#f28b82]">
            <X className="h-3 w-3" /> Remove
          </button>
        ) : (
          <p className="mt-1 text-xs text-[#9aa0a6]">Paste an image link for your cover.</p>
        )}
      </div>

      <Dialog open={open} onOpenChange={setOpen}>
        <DialogContent className="border-[#3c4043] bg-[#282a2c] text-[#e3e3e3]">
          <DialogHeader>
            <DialogTitle>Add a cover</DialogTitle>
          </DialogHeader>
          <Input
            autoFocus
            value={draft}
            onChange={(e) => setDraft(e.target.value)}
            placeholder="https://example.com/cover.jpg"
            className="border-[#3c4043] bg-[#1e1f20] text-[#e3e3e3] placeholder:text-[#9aa0a6]"
          />
          <DialogFooter>
            <Button variant="ghost" onClick={() => setOpen(false)} className="text-[#e3e3e3] hover:bg-white/10">
              Cancel
            </Button>
            <Button onClick={apply} className="bg-[#8ab4f8] text-[#062e6f] hover:bg-[#a8c7fa]">
              Use cover
            </Button>
          </DialogFooter>
        </DialogContent>
      </Dialog>
    </div>
  );
}