import { useState } from "react";
import { Link } from "@tanstack/react-router";
import { ChevronDown, LogOut, Menu, PenLine, Search } from "lucide-react";
import DocsLogo from "@/components/docs/DocsLogo";
import { Sheet, SheetContent, SheetHeader, SheetTitle, SheetTrigger } from "@/components/ui/sheet";
import {
  DropdownMenu,
  DropdownMenuContent,
  DropdownMenuItem,
  DropdownMenuLabel,
  DropdownMenuSeparator,
  DropdownMenuTrigger,
} from "@/components/ui/dropdown-menu";

const BROWSE_GENRES = [
  "Romance",
  "WaveWeaver Originals",
  "Fantasy",
  "Historical Fiction",
  "Humour",
  "Diverse Literature",
  "Science Fiction",
  "Non-Fiction",
  "Fanfiction",
  "Werewolf",
  "Short Stories",
  "Paranormal",
  "Horror",
  "Mystery",
  "The Splashers",
  "Poetry",
  "LGBTQ+",
  "New Adult",
  "Teen Fiction",
  "Editor's Picks",
  "Contemporary Literature",
  "Thriller",
  "Adventure",
];

const COMMUNITY_LINKS = [
  { label: "Patreon", href: "https://www.patreon.com/cw/JAPStudios/membership" },
  { label: "Merchandise", href: "https://sweet-shop.acggoods.com/" },
];

const navTrigger =
  "inline-flex items-center gap-1 rounded-sm px-2.5 py-1.5 text-[15px] text-[#e0e0e0] transition hover:bg-white/10 hover:text-white";

function SearchForm({ query, onQueryChange, onSearch, className = "" }) {
  const submit = (e) => {
    e.preventDefault();
    onSearch?.(query);
  };

  return (
    <form onSubmit={submit} className={`flex h-9 w-full overflow-hidden rounded-sm border border-[#c9c9c9] bg-white ${className}`}>
      <input
        value={query}
        onChange={(e) => onQueryChange(e.target.value)}
        placeholder="Search books, authors, genres"
        aria-label="Search books"
        className="min-w-0 flex-1 bg-white px-3 text-sm text-[#1a1a1a] outline-none placeholder:text-[#6b6b6b]"
      />
      <button
        type="submit"
        className="flex shrink-0 items-center gap-1.5 border-l border-[#c9c9c9] bg-[#f0f0f0] px-3 text-sm font-medium text-[#1a1a1a] transition hover:bg-[#e2e2e2]"
      >
        <Search className="h-4 w-4" />
        <span className="hidden sm:inline">Search Books</span>
      </button>
    </form>
  );
}

export default function HomeHeader({ user, isLoadingAuth, onSignIn, onSignOut, query = "", onQueryChange, onSearch }) {
  const [menuOpen, setMenuOpen] = useState(false);
  const name = user?.full_name || user?.email || "";
  const initial = (name || "?").charAt(0).toUpperCase();

  const pickGenre = (genre) => {
    onQueryChange?.(genre);
    onSearch?.(genre);
    setMenuOpen(false);
  };

  return (
    <header className="sticky top-0 z-30 border-b border-white/10 bg-[#1a1a1a]/95 backdrop-blur">
      <div className="mx-auto flex h-14 max-w-[1400px] items-center gap-3 px-4 sm:px-6">
        <Link to="/" className="flex shrink-0 items-center gap-2">
          <DocsLogo className="h-6 w-6" />
          <span className="text-[17px] font-semibold tracking-tight text-white">WaveWeaver</span>
        </Link>

        <nav className="hidden items-center gap-1 lg:flex">
          <DropdownMenu>
            <DropdownMenuTrigger asChild>
              <button type="button" className={navTrigger}>
                Browse
                <ChevronDown className="h-4 w-4 opacity-70" />
              </button>
            </DropdownMenuTrigger>
            <DropdownMenuContent align="start" className="w-[460px] border-[#3c4043] bg-[#222325] p-2 text-[#e3e3e3]">
              <div className="grid grid-cols-3 gap-0.5">
                {BROWSE_GENRES.map((genre) => (
                  <DropdownMenuItem
                    key={genre}
                    onSelect={() => pickGenre(genre)}
                    className="cursor-pointer px-2 py-1.5 text-sm focus:bg-white/10 focus:text-white"
                  >
                    {genre}
                  </DropdownMenuItem>
                ))}
              </div>
            </DropdownMenuContent>
          </DropdownMenu>

          <DropdownMenu>
            <DropdownMenuTrigger asChild>
              <button type="button" className={navTrigger}>
                Community
                <ChevronDown className="h-4 w-4 opacity-70" />
              </button>
            </DropdownMenuTrigger>
            <DropdownMenuContent align="start" className="w-48 border-[#3c4043] bg-[#222325] text-[#e3e3e3]">
              {COMMUNITY_LINKS.map((link) => (
                <DropdownMenuItem key={link.label} asChild className="focus:bg-white/10 focus:text-white">
                  <a href={link.href} target="_blank" rel="noreferrer">
                    {link.label}
                  </a>
                </DropdownMenuItem>
              ))}
            </DropdownMenuContent>
          </DropdownMenu>

          <DropdownMenu>
            <DropdownMenuTrigger asChild>
              <button type="button" className={navTrigger}>
                Write
                <ChevronDown className="h-4 w-4 opacity-70" />
              </button>
            </DropdownMenuTrigger>
            <DropdownMenuContent align="start" className="w-52 border-[#3c4043] bg-[#222325] text-[#e3e3e3]">
              <DropdownMenuItem asChild className="focus:bg-white/10 focus:text-white">
                <Link to="/story">Create a new story</Link>
              </DropdownMenuItem>
              <DropdownMenuItem asChild className="focus:bg-white/10 focus:text-white">
                <Link to="/library">My Stories</Link>
              </DropdownMenuItem>
            </DropdownMenuContent>
          </DropdownMenu>
        </nav>

        <SearchForm
          query={query}
          onQueryChange={onQueryChange}
          onSearch={onSearch}
          className="mx-auto hidden max-w-md md:flex"
        />

        <div className="ml-auto flex items-center gap-2 md:ml-0">
          {!isLoadingAuth && !user && (
            <button
              type="button"
              onClick={onSignIn}
              className="hidden rounded-sm bg-[#8ab4f8] px-4 py-1.5 text-sm font-medium text-[#062e6f] transition hover:bg-[#a8c7fa] sm:inline-flex"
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
                  className="hidden h-8 w-8 shrink-0 place-items-center rounded-full bg-[#8ab4f8] text-sm font-medium text-[#062e6f] sm:grid"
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
                  <Link to="/library">My library</Link>
                </DropdownMenuItem>
                <DropdownMenuItem onSelect={onSignOut} className="gap-2 focus:bg-[#3c4043] focus:text-[#e3e3e3]">
                  <LogOut className="h-4 w-4" />
                  Sign out
                </DropdownMenuItem>
              </DropdownMenuContent>
            </DropdownMenu>
          )}

          <Sheet open={menuOpen} onOpenChange={setMenuOpen}>
            <SheetTrigger asChild>
              <button
                type="button"
                aria-label="Open menu"
                className="grid h-9 w-9 place-items-center rounded-sm text-[#e0e0e0] transition hover:bg-white/10 lg:hidden"
              >
                <Menu className="h-5 w-5" />
              </button>
            </SheetTrigger>
            <SheetContent side="right" className="w-[86vw] max-w-sm overflow-y-auto border-[#3c4043] bg-[#1a1a1a] text-[#e3e3e3]">
              <SheetHeader>
                <SheetTitle className="text-white">Menu</SheetTitle>
              </SheetHeader>
              <div className="mt-4 space-y-6 pb-8">
                <section>
                  <p className="mb-2 text-xs font-semibold uppercase tracking-wider text-[#9aa0a6]">Browse</p>
                  <div className="grid grid-cols-2 gap-1">
                    {BROWSE_GENRES.map((genre) => (
                      <button
                        key={genre}
                        type="button"
                        onClick={() => pickGenre(genre)}
                        className="rounded-sm px-2 py-1.5 text-left text-sm text-[#e0e0e0] transition hover:bg-white/10 hover:text-white"
                      >
                        {genre}
                      </button>
                    ))}
                  </div>
                </section>

                <section>
                  <p className="mb-2 text-xs font-semibold uppercase tracking-wider text-[#9aa0a6]">Community</p>
                  {COMMUNITY_LINKS.map((link) => (
                    <a
                      key={link.label}
                      href={link.href}
                      target="_blank"
                      rel="noreferrer"
                      className="block rounded-sm px-2 py-1.5 text-sm text-[#e0e0e0] transition hover:bg-white/10 hover:text-white"
                    >
                      {link.label}
                    </a>
                  ))}
                </section>

                <section>
                  <p className="mb-2 text-xs font-semibold uppercase tracking-wider text-[#9aa0a6]">Write</p>
                  <Link
                    to="/story"
                    onClick={() => setMenuOpen(false)}
                    className="flex items-center gap-2 rounded-sm px-2 py-1.5 text-sm text-[#e0e0e0] transition hover:bg-white/10 hover:text-white"
                  >
                    <PenLine className="h-4 w-4" />
                    Create a new story
                  </Link>
                  <Link
                    to="/library"
                    onClick={() => setMenuOpen(false)}
                    className="block rounded-sm px-2 py-1.5 text-sm text-[#e0e0e0] transition hover:bg-white/10 hover:text-white"
                  >
                    My Stories
                  </Link>
                </section>

                <section className="border-t border-white/10 pt-4">
                  {!isLoadingAuth && !user && (
                    <button
                      type="button"
                      onClick={() => {
                        setMenuOpen(false);
                        onSignIn?.();
                      }}
                      className="w-full rounded-sm bg-[#8ab4f8] px-4 py-2 text-sm font-medium text-[#062e6f] transition hover:bg-[#a8c7fa]"
                    >
                      Sign in
                    </button>
                  )}
                  {user && (
                    <>
                      <div className="mb-2 px-2">
                        <div className="truncate text-sm">{name || "Signed in"}</div>
                        <div className="truncate text-xs text-[#9aa0a6]">{user.email}</div>
                      </div>
                      <button
                        type="button"
                        onClick={() => {
                          setMenuOpen(false);
                          onSignOut?.();
                        }}
                        className="flex w-full items-center gap-2 rounded-sm px-2 py-1.5 text-sm text-[#e0e0e0] transition hover:bg-white/10 hover:text-white"
                      >
                        <LogOut className="h-4 w-4" />
                        Sign out
                      </button>
                    </>
                  )}
                </section>
              </div>
            </SheetContent>
          </Sheet>
        </div>
      </div>

      <div className="px-4 pb-3 md:hidden">
        <SearchForm query={query} onQueryChange={onQueryChange} onSearch={onSearch} />
      </div>
    </header>
  );
}