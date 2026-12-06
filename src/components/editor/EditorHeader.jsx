import { Link } from "@tanstack/react-router";
import { ArrowLeft, Cloud, CloudOff, Loader2, LogOut, Star } from "lucide-react";
import {
    DropdownMenu,
    DropdownMenuContent,
    DropdownMenuItem,
    DropdownMenuLabel,
    DropdownMenuSeparator,
    DropdownMenuTrigger,
} from "@/components/ui/dropdown-menu";
import DocsLogo from "@/components/docs/DocsLogo";
import { cn } from "@/lib/utils";

const STATUS_LABEL = {
    saved: "All changes saved",
    saving: "Saving…",
    error: "Not saved",
};

export default function EditorHeader({
    title,
    onTitleChange,
    status,
    user,
    starred,
    onToggleStar,
    onShare,
    onSignOut,
}) {
    const name = user?.full_name || user?.email || "";
    const initial = (name || "?").charAt(0).toUpperCase();
    const StatusIcon = status === "saving" ? Loader2 : status === "error" ? CloudOff : Cloud;

    return (
        <div className="flex h-14 items-center gap-1 border-b border-[#2f3033] bg-[#1e1f20] px-2 sm:px-3">
            <Link
                to="/"
                aria-label="Back to Docs"
                className="grid h-10 w-10 shrink-0 place-items-center rounded-full text-[#c4c7c5] transition hover:bg-white/10"
            >
                <ArrowLeft className="h-5 w-5" />
            </Link>

            <DocsLogo className="hidden h-8 w-8 shrink-0 sm:block" />

            <div className="flex min-w-0 flex-1 items-center gap-1 px-1">
                <input
                    value={title}
                    onChange={(e) => onTitleChange(e.target.value)}
                    aria-label="Document title"
                    className="min-w-0 max-w-[520px] flex-1 truncate rounded px-2 py-1 text-[15px] text-[#e3e3e3] outline-none transition hover:bg-white/5 focus:bg-[#282a2c]"
                />
                <button
                    type="button"
                    onClick={onToggleStar}
                    aria-label={starred ? "Remove from starred" : "Add to starred"}
                    className={cn(
                        "grid h-8 w-8 shrink-0 place-items-center rounded-full transition hover:bg-white/10",
                        starred ? "text-[#fdd663]" : "text-[#9aa0a6]"
                    )}
                >
                    <Star className={cn("h-4 w-4", starred && "fill-[#fdd663]")} />
                </button>
            </div>

            <div className="hidden items-center gap-1.5 pr-2 text-xs text-[#c4c7c5] sm:flex">
                <StatusIcon className={status === "saving" ? "h-4 w-4 animate-spin" : "h-4 w-4"} />
                <span>{STATUS_LABEL[status] || STATUS_LABEL.saved}</span>
            </div>

            <button
                type="button"
                onClick={onShare}
                className="h-9 shrink-0 rounded-full bg-[#8ab4f8] px-4 text-sm font-medium text-[#062e6f] transition hover:bg-[#a8c7fa] sm:px-5"
            >
                Share
            </button>

            <DropdownMenu>
                <DropdownMenuTrigger asChild>
                    <button
                        type="button"
                        aria-label="Account"
                        className="ml-1 grid h-9 w-9 shrink-0 place-items-center rounded-full bg-[#8ab4f8] text-sm font-medium text-[#062e6f]"
                    >
                        {initial}
                    </button>
                </DropdownMenuTrigger>
                <DropdownMenuContent align="end" className="w-64 border-[#3c4043] bg-[#282a2c] text-[#e3e3e3]">
                    <DropdownMenuLabel className="font-normal">
                        <div className="truncate text-sm">{name || "Signed in"}</div>
                        <div className="truncate text-xs text-[#9aa0a6]">{user?.email}</div>
                    </DropdownMenuLabel>
                    <DropdownMenuSeparator className="bg-[#3c4043]" />
                    <DropdownMenuItem onSelect={onSignOut} className="gap-2 focus:bg-[#3c4043] focus:text-[#e3e3e3]">
                        <LogOut className="h-4 w-4" />
                        Sign out
                    </DropdownMenuItem>
                </DropdownMenuContent>
            </DropdownMenu>
        </div>
    );
}