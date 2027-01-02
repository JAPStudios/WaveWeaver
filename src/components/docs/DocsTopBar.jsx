import { useState } from "react";
import { Link } from "@tanstack/react-router";
import { FilePlus2, HelpCircle, LogOut, Menu, Search, Upload, X } from "lucide-react";
import {
    DropdownMenu,
    DropdownMenuContent,
    DropdownMenuItem,
    DropdownMenuLabel,
    DropdownMenuSeparator,
    DropdownMenuTrigger
} from
    "@/components/ui/dropdown-menu";
import DocsLogo from "./DocsLogo";
import LibraryHelp from "./LibraryHelp";
import ImportDialog from "./ImportDialog";

export default function DocsTopBar({ query, onQueryChange, user, onSignOut, onSignIn, onNewDocument, onImport }) {
    const [helpOpen, setHelpOpen] = useState(false);
    const [importOpen, setImportOpen] = useState(false);
    const name = user?.full_name || user?.email || "";
    const initial = (name || "?").charAt(0).toUpperCase();

    return (
        <header className="sticky top-0 z-30 border-b border-[#2f3033] bg-[#131314]">
            <div className="flex h-16 items-center gap-1 px-2 sm:px-4">
                <DropdownMenu>
                    <DropdownMenuTrigger asChild>
                        <button
                            type="button"
                            aria-label="Main menu"
                            className="grid h-10 w-10 shrink-0 place-items-center rounded-full text-[#c4c7c5] transition hover:bg-white/10">

                            <Menu className="h-5 w-5" />
                        </button>
                    </DropdownMenuTrigger>
                    <DropdownMenuContent align="start" className="w-56 border-[#3c4043] bg-[#282a2c] text-[#e3e3e3]">
                        <DropdownMenuItem
                            onSelect={onNewDocument}
                            className="gap-2 focus:bg-[#3c4043] focus:text-[#e3e3e3]">

                            <FilePlus2 className="h-4 w-4" />
                            New document
                        </DropdownMenuItem>
                        <DropdownMenuItem
                            onSelect={() => setImportOpen(true)}
                            className="gap-2 focus:bg-[#3c4043] focus:text-[#e3e3e3]">

                            <Upload className="h-4 w-4" />
                            Import document
                        </DropdownMenuItem>
                        <DropdownMenuItem
                            onSelect={() => setHelpOpen(true)}
                            className="gap-2 focus:bg-[#3c4043] focus:text-[#e3e3e3]">

                            <HelpCircle className="h-4 w-4" />
                            Help
                        </DropdownMenuItem>
                        <DropdownMenuSeparator className="bg-[#3c4043]" />
                        <DropdownMenuItem
                            onSelect={user ? onSignOut : onSignIn}
                            className="gap-2 focus:bg-[#3c4043] focus:text-[#e3e3e3]">

                            <LogOut className="h-4 w-4" />
                            {user ? "Sign out" : "Sign in"}
                        </DropdownMenuItem>
                    </DropdownMenuContent>
                </DropdownMenu>

                <Link to="/library" className="flex shrink-0 items-center gap-2 rounded px-1 py-1">
                    <DocsLogo className="h-[26px] w-[26px]" />
                    <span className="hidden text-[22px] leading-none text-[#e3e3e3] sm:block">Docs</span>
                </Link>

                <div className="mx-auto w-full max-w-[720px] px-2 sm:px-6">
                    <div className="flex h-12 items-center gap-3 rounded-full bg-[#1e1f20] px-4 ring-1 ring-transparent transition focus-within:bg-[#282a2c] focus-within:ring-[#8ab4f8]">
                        <Search className="h-5 w-5 shrink-0 text-[#c4c7c5]" />
                        <input
                            value={query}
                            onChange={(e) => onQueryChange(e.target.value)}
                            placeholder="Search documents"
                            aria-label="Search documents"
                            className="min-w-0 flex-1 bg-transparent text-sm text-[#e3e3e3] outline-none placeholder:text-[#9aa0a6]" />

                        {query ?
                            <button
                                type="button"
                                onClick={() => onQueryChange("")}
                                aria-label="Clear search"
                                className="grid h-8 w-8 shrink-0 place-items-center rounded-full text-[#c4c7c5] transition hover:bg-white/10">

                                <X className="h-4 w-4" />
                            </button> :
                            null}
                    </div>
                </div>

                <button
                    type="button"
                    onClick={() => setHelpOpen(true)}
                    aria-label="Help"
                    className="hidden h-10 w-10 place-items-center rounded-full text-[#c4c7c5] transition hover:bg-white/10 sm:grid">

                    <HelpCircle className="h-5 w-5" />
                </button>

                <DropdownMenu>
                    <DropdownMenuTrigger asChild>
                        <button
                            type="button"
                            aria-label="Account"
                            className="ml-1 grid h-9 w-9 shrink-0 place-items-center rounded-full bg-[#8ab4f8] text-sm font-medium text-[#062e6f] ring-2 ring-transparent transition hover:ring-white/20">

                            {initial}
                        </button>
                    </DropdownMenuTrigger>
                    <DropdownMenuContent align="end" className="w-64 border-[#3c4043] bg-[#282a2c] text-[#e3e3e3]">
                        <DropdownMenuLabel className="font-normal">
                            <div className="truncate text-sm">{name || "Signed in"}</div>
                            <div className="truncate text-xs text-[#9aa0a6]">{user?.email}</div>
                        </DropdownMenuLabel>
                        <DropdownMenuSeparator className="bg-[#3c4043]" />
                        <DropdownMenuItem
                            onSelect={onNewDocument}
                            className="gap-2 focus:bg-[#3c4043] focus:text-[#e3e3e3]">

                            <FilePlus2 className="h-4 w-4" />
                            New document
                        </DropdownMenuItem>
                        <DropdownMenuItem
                            onSelect={user ? onSignOut : onSignIn}
                            className="gap-2 focus:bg-[#3c4043] focus:text-[#e3e3e3]">

                            <LogOut className="h-4 w-4" />
                            {user ? "Sign out" : "Sign in"}
                        </DropdownMenuItem>
                    </DropdownMenuContent>
                </DropdownMenu>
            </div>

            <LibraryHelp open={helpOpen} onOpenChange={setHelpOpen} />
            <ImportDialog open={importOpen} onOpenChange={setImportOpen} onImport={onImport} />
        </header>);

}