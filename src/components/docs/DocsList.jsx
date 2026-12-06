import { useState } from "react";
import { format } from "date-fns";
import { FileText, MoreVertical, Pencil, Star, Trash2 } from "lucide-react";
import { Button } from "@/components/ui/button";
import { Dialog, DialogContent, DialogFooter, DialogHeader, DialogTitle } from "@/components/ui/dialog";
import {
    AlertDialog,
    AlertDialogAction,
    AlertDialogCancel,
    AlertDialogContent,
    AlertDialogDescription,
    AlertDialogFooter,
    AlertDialogHeader,
    AlertDialogTitle
} from
    "@/components/ui/alert-dialog";
import { Input } from "@/components/ui/input";
import {
    DropdownMenu,
    DropdownMenuContent,
    DropdownMenuItem,
    DropdownMenuSeparator,
    DropdownMenuTrigger
} from
    "@/components/ui/dropdown-menu";
import { cn } from "@/lib/utils";

function formatOpened(value) {
    if (!value) return "—";
    const date = new Date(value);
    if (Number.isNaN(date.getTime())) return "—";
    return format(date, "MMM d, yyyy");
}

export default function DocsList({ docs, emptyLabel, onOpen, onCreate, onRename, onDelete, onStar }) {
    const [renaming, setRenaming] = useState(null);
    const [draft, setDraft] = useState("");
    const [removing, setRemoving] = useState(null);

    const startRename = (doc) => {
        setRenaming(doc);
        setDraft(doc.title || "");
    };

    const submitRename = () => {
        const next = draft.trim();
        if (renaming && next && next !== renaming.title) onRename(renaming.id, next);
        setRenaming(null);
    };

    return (
        <section className="mt-4">
            <div className="hidden grid-cols-[minmax(0,1fr)_150px_140px_88px] items-center gap-2 border-b border-[#2f3033] px-3 pb-2 text-xs text-[#9aa0a6] sm:grid">
                <span>Name</span>
                <span>Owner</span>
                <span>Last opened</span>
                <span />
            </div>

            {docs.length === 0 ?
                <div className="mt-6 flex flex-col items-center justify-center rounded-lg border border-dashed border-[#3c4043] px-6 py-16 text-center">
                    <FileText className="h-10 w-10 text-[#5f6368]" />
                    <p className="mt-4 text-sm text-[#e3e3e3]">{emptyLabel || "No documents yet"}</p>
                    <p className="mt-1 text-xs text-[#9aa0a6]">Pick a template above to start writing.</p>
                    <Button onClick={onCreate} className="mt-6 rounded-full bg-[#8ab4f8] px-5 text-[#062e6f] hover:bg-[#a8c7fa]">
                        Blank document
                    </Button>
                </div> :

                <ul className="mt-1">
                    {docs.map((doc) =>
                        <li key={doc.id} className="group/row">
                            <div
                                role="button"
                                tabIndex={0}
                                onClick={() => onOpen(doc)}
                                onKeyDown={(e) => {
                                    if (e.key === "Enter" || e.key === " ") {
                                        e.preventDefault();
                                        onOpen(doc);
                                    }
                                }}
                                className="grid cursor-pointer grid-cols-[minmax(0,1fr)_88px] items-center gap-2 rounded-lg px-3 py-2 outline-none transition hover:bg-[#1e1f20] focus-visible:bg-[#1e1f20] sm:grid-cols-[minmax(0,1fr)_150px_140px_88px] hidden">

                                <div className="flex min-w-0 items-center gap-3 hidden">
                                    <span className="grid h-8 w-8 shrink-0 place-items-center rounded bg-[#282a2c]">
                                        <FileText className="h-4 w-4 text-[#8ab4f8]" />
                                    </span>
                                    <span className="min-w-0">
                                        <span className="block truncate text-sm text-[#e3e3e3]">
                                            {doc.title || "Untitled document"}
                                        </span>
                                        <span className="block truncate text-[11px] text-[#9aa0a6] sm:hidden">
                                            {formatOpened(doc.last_opened)}
                                        </span>
                                    </span>
                                </div>

                                <div className="hidden items-center gap-2 sm:flex">
                                    <span className="grid h-6 w-6 place-items-center rounded-full bg-[#5f6368] text-[10px] text-[#e3e3e3]">
                                        You
                                    </span>
                                    <span className="truncate text-xs text-[#c4c7c5]">me</span>
                                </div>

                                <div className="hidden text-xs text-[#c4c7c5] sm:block">{formatOpened(doc.last_opened)}</div>

                                <div className="flex items-center justify-end gap-0.5 hidden">
                                    <button
                                        type="button"
                                        aria-label={doc.starred ? "Remove from starred" : "Add to starred"}
                                        onClick={(e) => {
                                            e.stopPropagation();
                                            onStar(doc.id);
                                        }}
                                        className={cn(
                                            "grid h-8 w-8 place-items-center rounded-full transition hover:bg-white/10",
                                            doc.starred ?
                                                "text-[#fdd663]" :
                                                "text-[#c4c7c5] opacity-0 group-hover/row:opacity-100 focus-visible:opacity-100"
                                        )}>

                                        <Star className={cn("h-4 w-4", doc.starred && "fill-[#fdd663]")} />
                                    </button>

                                    <DropdownMenu>
                                        <DropdownMenuTrigger asChild>
                                            <button
                                                type="button"
                                                aria-label={`More actions for ${doc.title || "document"}`}
                                                onClick={(e) => e.stopPropagation()}
                                                className="grid h-8 w-8 place-items-center rounded-full text-[#c4c7c5] transition hover:bg-white/10 hidden">

                                                <MoreVertical className="h-4 w-4" />
                                            </button>
                                        </DropdownMenuTrigger>
                                        <DropdownMenuContent
                                            align="end"
                                            className="w-48 border-[#3c4043] bg-[#282a2c] text-[#e3e3e3]"
                                            onClick={(e) => e.stopPropagation()}>

                                            <DropdownMenuItem
                                                className="gap-2 focus:bg-[#3c4043] focus:text-[#e3e3e3]"
                                                onSelect={() => startRename(doc)}>

                                                <Pencil className="h-4 w-4" />
                                                Rename
                                            </DropdownMenuItem>
                                            <DropdownMenuItem
                                                className="gap-2 focus:bg-[#3c4043] focus:text-[#e3e3e3]"
                                                onSelect={() => onStar(doc.id)}>

                                                <Star className="h-4 w-4" />
                                                {doc.starred ? "Remove from starred" : "Add to starred"}
                                            </DropdownMenuItem>
                                            <DropdownMenuSeparator className="bg-[#3c4043]" />
                                            <DropdownMenuItem
                                                className="gap-2 text-[#f28b82] focus:bg-[#3c4043] focus:text-[#f28b82]"
                                                onSelect={() => setRemoving(doc)}>

                                                <Trash2 className="h-4 w-4" />
                                                Remove
                                            </DropdownMenuItem>
                                        </DropdownMenuContent>
                                    </DropdownMenu>
                                </div>
                            </div>
                        </li>
                    )}
                </ul>
            }

            <Dialog open={!!renaming} onOpenChange={(open) => !open && setRenaming(null)}>
                <DialogContent className="border-[#3c4043] bg-[#282a2c] text-[#e3e3e3] sm:max-w-md">
                    <DialogHeader>
                        <DialogTitle className="text-base font-medium">Rename document</DialogTitle>
                    </DialogHeader>
                    <Input
                        autoFocus
                        value={draft}
                        onChange={(e) => setDraft(e.target.value)}
                        onKeyDown={(e) => e.key === "Enter" && submitRename()}
                        className="border-[#3c4043] bg-[#1e1f20] text-[#e3e3e3] placeholder:text-[#9aa0a6] focus-visible:ring-[#8ab4f8]" />

                    <DialogFooter>
                        <Button
                            variant="ghost"
                            onClick={() => setRenaming(null)}
                            className="text-[#c4c7c5] hover:bg-white/10 hover:text-[#e3e3e3]">

                            Cancel
                        </Button>
                        <Button onClick={submitRename} className="bg-[#8ab4f8] text-[#062e6f] hover:bg-[#a8c7fa]">
                            Save
                        </Button>
                    </DialogFooter>
                </DialogContent>
            </Dialog>

            <AlertDialog open={!!removing} onOpenChange={(open) => !open && setRemoving(null)}>
                <AlertDialogContent className="border-[#3c4043] bg-[#282a2c] text-[#e3e3e3]">
                    <AlertDialogHeader>
                        <AlertDialogTitle className="text-base font-medium">
                            Remove “{removing?.title || "Untitled document"}”?
                        </AlertDialogTitle>
                        <AlertDialogDescription className="text-[#9aa0a6]">
                            This document will be permanently deleted.
                        </AlertDialogDescription>
                    </AlertDialogHeader>
                    <AlertDialogFooter>
                        <AlertDialogCancel className="border-[#3c4043] bg-transparent text-[#c4c7c5] hover:bg-white/10 hover:text-[#e3e3e3]">
                            Cancel
                        </AlertDialogCancel>
                        <AlertDialogAction
                            onClick={() => {
                                if (removing) onDelete(removing.id);
                                setRemoving(null);
                            }}
                            className="bg-[#f28b82] text-[#3c0b08] hover:bg-[#f6aea9]">

                            Remove
                        </AlertDialogAction>
                    </AlertDialogFooter>
                </AlertDialogContent>
            </AlertDialog>
        </section>);

}