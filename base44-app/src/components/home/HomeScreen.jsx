import { useMemo, useState } from "react";
import { useQuery } from "@tanstack/react-query";
import { base44 } from "@/api/base44Client";
import { useAuth } from "@/lib/AuthContext";
import { CLASSICS, CLASSIC_BY_ID, buildClassicRows } from "@/lib/literature";
import HomeHeader from "@/components/home/HomeHeader";
import HeroBillboard from "@/components/home/HeroBillboard";
import WorkRow from "@/components/home/WorkRow";

const FEATURED = CLASSIC_BY_ID["dracula"];

export default function HomeScreen() {
  const { user, isLoadingAuth, navigateToLogin, logout } = useAuth();
  const [query, setQuery] = useState("");
  const [activeQuery, setActiveQuery] = useState("");

  const published = useQuery({
    queryKey: ["published-stories"],
    queryFn: async () => {
      const page = await base44.entities.Document.filter(
        { published: true },
        { sort: "-updated_date", limit: 40 }
      );
      return page?.items ?? [];
    },
    retry: false,
  });

  const classicRows = useMemo(() => buildClassicRows(), []);

  const storyWorks = useMemo(
    () =>
      (published.data || []).map((doc) => ({
        id: doc.id,
        title: doc.title || "Untitled story",
        author: doc.author_name || "WaveWeaver author",
        coverUrl: doc.cover_url || "",
        palette: ["#2f3a4a", "#0e1116"],
      })),
    [published.data]
  );

  const storyRow = useMemo(() => {
    return storyWorks.length ? { id: "waveweaver-stories", label: "Published on WaveWeaver", works: storyWorks } : null;
  }, [storyWorks]);

  const term = activeQuery.trim().toLowerCase();
  const results = useMemo(() => {
    if (!term) return null;
    const all = [...storyWorks, ...CLASSICS];
    const seen = new Set();
    return all.filter((work) => {
      if (seen.has(work.id)) return false;
      const haystack = [work.title, work.author, ...(work.genres || [])].join(" ").toLowerCase();
      if (!haystack.includes(term)) return false;
      seen.add(work.id);
      return true;
    });
  }, [term, storyWorks]);

  return (
    <div className="min-h-screen bg-[#0b0b0d] text-[#e3e3e3]">
      <HomeHeader
        user={user}
        isLoadingAuth={isLoadingAuth}
        onSignIn={navigateToLogin}
        onSignOut={logout}
        query={query}
        onQueryChange={setQuery}
        onSearch={(value) => setActiveQuery(value ?? "")}
      />
      {!results && <HeroBillboard work={FEATURED} />}
      <main className="relative z-10 space-y-8 pb-16 pt-2">
        {results ? (
          results.length ? (
            <WorkRow label={`Search results for “${activeQuery.trim()}”`} works={results} />
          ) : (
            <p className="px-4 py-10 text-center text-sm text-[#9aa0a6] sm:px-10">
              No books found for “{activeQuery.trim()}”.
            </p>
          )
        ) : (
          <>
            {storyRow && <WorkRow label={storyRow.label} works={storyRow.works} />}
            {classicRows.map((row) => (
              <WorkRow key={row.id} label={row.label} works={row.works} />
            ))}
          </>
        )}
      </main>
    </div>
  );
}