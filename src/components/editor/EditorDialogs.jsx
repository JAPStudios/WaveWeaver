import {
    Dialog,
    DialogContent,
    DialogDescription,
    DialogFooter,
    DialogHeader,
    DialogTitle,
} from "@/components/ui/dialog";
import {
    AlertDialog,
    AlertDialogAction,
    AlertDialogCancel,
    AlertDialogContent,
    AlertDialogDescription,
    AlertDialogFooter,
    AlertDialogHeader,
    AlertDialogTitle,
} from "@/components/ui/alert-dialog";
import { Button } from "@/components/ui/button";

const SHORTCUTS = [
    ["Bold", "Ctrl + B"],
    ["Italic", "Ctrl + I"],
    ["Underline", "Ctrl + U"],
    ["Undo", "Ctrl + Z"],
    ["Redo", "Ctrl + Y"],
    ["Select all", "Ctrl + A"],
    ["Insert link", "Ctrl + K"],
];

function Row({ label, value }) {
    return (
        <div className="flex items-center justify-between border-b border-[#3c4043] py-2 last:border-0">
            <span className="text-sm text-[#c4c7c5]">{label}</span>
            <span className="text-sm text-[#e3e3e3]">{value}</span>
        </div>
    );
}

export default function EditorDialogs({ mode, onClose, words, characters, title, onDelete }) {
    const open = ["wordcount", "shortcuts", "about", "share"].includes(mode);

    return (
        <>
            <Dialog open={open} onOpenChange={(next) => !next && onClose()}>
                <DialogContent className="border-[#3c4043] bg-[#282a2c] text-[#e3e3e3] sm:max-w-md">
                    {mode === "wordcount" && (
                        <>
                            <DialogHeader>
                                <DialogTitle className="text-base font-medium">Word count</DialogTitle>
                            </DialogHeader>
                            <div>
                                <Row label="Pages" value="1" />
                                <Row label="Words" value={words} />
                                <Row label="Characters" value={characters} />
                            </div>
                            <DialogFooter>
                                <Button onClick={onClose} className="bg-[#8ab4f8] text-[#062e6f] hover:bg-[#a8c7fa]">
                                    Close
                                </Button>
                            </DialogFooter>
                        </>
                    )}

                    {mode === "shortcuts" && (
                        <>
                            <DialogHeader>
                                <DialogTitle className="text-base font-medium">Keyboard shortcuts</DialogTitle>
                            </DialogHeader>
                            <div>
                                {SHORTCUTS.map(([label, keys]) => (
                                    <Row key={label} label={label} value={keys} />
                                ))}
                            </div>
                            <DialogFooter>
                                <Button onClick={onClose} className="bg-[#8ab4f8] text-[#062e6f] hover:bg-[#a8c7fa]">
                                    Close
                                </Button>
                            </DialogFooter>
                        </>
                    )}

                    {mode === "about" && (
                        <>
                            <DialogHeader>
                                <DialogTitle className="text-base font-medium">WaveWeaver Docs</DialogTitle>
                                <DialogDescription className="text-[#9aa0a6]">
                                    A quiet place to draft stories, poems and essays. Everything you write saves to your own
                                    library as you go.
                                </DialogDescription>
                            </DialogHeader>
                            <DialogFooter>
                                <Button onClick={onClose} className="bg-[#8ab4f8] text-[#062e6f] hover:bg-[#a8c7fa]">
                                    Close
                                </Button>
                            </DialogFooter>
                        </>
                    )}

                    {mode === "share" && (
                        <>
                            <DialogHeader>
                                <DialogTitle className="text-base font-medium">Share “{title || "Untitled document"}”</DialogTitle>
                                <DialogDescription className="text-[#9aa0a6]">
                                    This document is private to your account. Only you can open it from your library.
                                </DialogDescription>
                            </DialogHeader>
                            <DialogFooter>
                                <Button onClick={onClose} className="bg-[#8ab4f8] text-[#062e6f] hover:bg-[#a8c7fa]">
                                    Got it
                                </Button>
                            </DialogFooter>
                        </>
                    )}
                </DialogContent>
            </Dialog>

            <AlertDialog open={mode === "delete"} onOpenChange={(next) => !next && onClose()}>
                <AlertDialogContent className="border-[#3c4043] bg-[#282a2c] text-[#e3e3e3]">
                    <AlertDialogHeader>
                        <AlertDialogTitle className="text-base font-medium">
                            Delete “{title || "Untitled document"}”?
                        </AlertDialogTitle>
                        <AlertDialogDescription className="text-[#9aa0a6]">
                            This document will be permanently deleted from your library.
                        </AlertDialogDescription>
                    </AlertDialogHeader>
                    <AlertDialogFooter>
                        <AlertDialogCancel className="border-[#3c4043] bg-transparent text-[#c4c7c5] hover:bg-white/10 hover:text-[#e3e3e3]">
                            Cancel
                        </AlertDialogCancel>
                        <AlertDialogAction
                            onClick={onDelete}
                            className="bg-[#f28b82] text-[#3c0b08] hover:bg-[#f6aea9]"
                        >
                            Delete
                        </AlertDialogAction>
                    </AlertDialogFooter>
                </AlertDialogContent>
            </AlertDialog>
        </>
    );
}