import {
    Dialog,
    DialogContent,
    DialogDescription,
    DialogFooter,
    DialogHeader,
    DialogTitle,
} from "@/components/ui/dialog";
import { Button } from "@/components/ui/button";

const TIPS = [
    ["Start from a template", "Choose a card under “Start a new document” to open a ready-made page."],
    ["Your writing saves itself", "Every change is stored as you type — the editor shows “All changes saved”."],
    ["Format like Docs", "The editor toolbar covers headings, fonts, lists, alignment and links."],
    ["Private by default", "Documents live in your library and only your account can open them."],
];

export default function LibraryHelp({ open, onOpenChange }) {
    return (
        <Dialog open={open} onOpenChange={onOpenChange}>
            <DialogContent className="border-[#3c4043] bg-[#282a2c] text-[#e3e3e3] sm:max-w-lg">
                <DialogHeader>
                    <DialogTitle className="text-base font-medium">WaveWeaver Docs</DialogTitle>
                    <DialogDescription className="text-[#9aa0a6]">
                        A quiet place to draft stories, poems and essays.
                    </DialogDescription>
                </DialogHeader>
                <ul className="space-y-4">
                    {TIPS.map(([title, body]) => (
                        <li key={title}>
                            <p className="text-sm text-[#e3e3e3]">{title}</p>
                            <p className="mt-0.5 text-xs leading-relaxed text-[#9aa0a6]">{body}</p>
                        </li>
                    ))}
                </ul>
                <DialogFooter>
                    <Button onClick={() => onOpenChange(false)} className="bg-[#8ab4f8] text-[#062e6f] hover:bg-[#a8c7fa]">
                        Got it
                    </Button>
                </DialogFooter>
            </DialogContent>
        </Dialog>
    );
}