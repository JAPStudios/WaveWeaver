import { Link } from "@tanstack/react-router";
import { LogOut, PenLine, Library as LibraryIcon } from "lucide-react";
import DocsLogo from "@/components/docs/DocsLogo";
import {
  DropdownMenu,
  DropdownMenuContent,
  DropdownMenuItem,
  DropdownMenuLabel,
  DropdownMenuSeparator,
  DropdownMenuTrigger,
} from "@/components/ui/dropdown-menu";

export default function HomeHeader({ user, isLoadingAuth, onSignIn, onSignOut }) {
  const name = user?.full_name || user?.email || "";
  const initial = (name || "?").charAt(0).toUpperCase();

  return (
    <header className="sticky top-0 z-30 border-b border-white/10 bg-[#0b0b0d]/90 backdrop-blur">
      <div className="flex h-14 items-center gap-2 px-4 sm:px-10">
        <Link to="/" className="flex items-center gap-2">
          <DocsLogo className="h-6 w-6" />
          <span className="text-[17px] font-semibold tracking-tight text-white">WaveWeaver</span>
        </Link>

        <nav className="ml-auto flex items-center gap-1 sm:gap-2">
          <Link
            to="/library"
            className="hidden items-center gap-1.5 rounded-full px-3 py-1.5 text-sm text-[#c4c7c5] transition hover:bg-white/10 hover:text-white sm:inline-flex"
          >
            <LibraryIcon className="h-4 w-4" />
            Library
          </Link>
          <Link
            to="/story"
            className="inline-flex items-center gap-1.5 rounded-full px-3 py-1.5 text-sm text-[#c4c7c5] transition hover:bg-white/10 hover:text-white"
          >
            <PenLine className="h-4 w-4" />
            Write
          </Link>

          {!isLoadingAuth && !user && (
            <button
              type="button"
              onClick={onSignIn}
              className="rounded-full bg-[#8ab4f8] px-4 py-1.5 text-sm font-medium text-[#062e6f] transition hover:bg-[#a8c7fa]"
            >
              Sign in
            </button>
          )}

          {user && (
            <DropdownMenu>
              <DropdownMenuTrigger asChild>
                <button
                  type="button"
                  aria-label="Account"
                  className="ml-1 grid h-8 w-8 shrink-0 place-items-center rounded-full bg-[#8ab4f8] text-sm font-medium text-[#062e6f]"
                >
                  {initial}
                </button>
              </DropdownMenuTrigger>
              <DropdownMenuContent align="end" className="w-60 border-[#3c4043] bg-[#282a2c] text-[#e3e3e3]">
                <DropdownMenuLabel className="font-normal">
                  <div className="truncate text-sm">{name || "Signed in"}</div>
                  <div className="truncate text-xs text-[#9aa0a6]">{user.email}</div>
                </DropdownMenuLabel>
                <DropdownMenuSeparator className="bg-[#3c4043]" />
                <DropdownMenuItem asChild className="gap-2 focus:bg-[#3c4043] focus:text-[#e3e3e3]">
                  <Link to="/library">
                    <LibraryIcon className="h-4 w-4" />
                    My library
                  </Link>
                </DropdownMenuItem>
                <DropdownMenuItem onSelect={onSignOut} className="gap-2 focus:bg-[#3c4043] focus:text-[#e3e3e3]">
                  <LogOut className="h-4 w-4" />
                  Sign out
                </DropdownMenuItem>
              </DropdownMenuContent>
            </DropdownMenu>
          )}
        </nav>
      </div>
    </header>
  );
}