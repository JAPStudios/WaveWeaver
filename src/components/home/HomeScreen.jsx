import { useMemo } from "react";
import { useQuery } from "@tanstack/react-query";
import { base44 } from "@/api/base44Client";
import { useAuth } from "@/lib/AuthContext";
import { CLASSIC_BY_ID, buildClassicRows } from "@/lib/literature";
import HomeHeader from "@/components/home/HomeHeader";
import HeroBillboard from "@/components/home/HeroBillboard";
import WorkRow from "@/components/home/WorkRow";

const FEATURED = CLASSIC_BY_ID["dracula"];

export default function HomeScreen() {
  const { user, isLoadingAuth, navigateToLogin, logout } = useAuth();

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

  const storyRow = useMemo(() => {
    const works = (published.data || []).map((doc) => ({
      id: doc.id,
      title: doc.title || "Untitled story",
      author: doc.author_name || "WaveWeaver author",
      coverUrl: doc.cover_url || "",
      palette: ["#2f3a4a", "#0e1116"],
    }));
    return works.length ? { id: "waveweaver-stories", label: "Published on WaveWeaver", works } : null;
  }, [published.data]);

  return (
    <div className="min-h-screen bg-[#0b0b0d] text-[#e3e3e3]">
      <HomeHeader
        user={user}
        isLoadingAuth={isLoadingAuth}
        onSignIn={navigateToLogin}
        onSignOut={logout}
      />
      <HeroBillboard work={FEATURED} />
      <main className="relative z-10 space-y-8 pb-16 pt-2">
        {storyRow && <WorkRow label={storyRow.label} works={storyRow.works} />}
        {classicRows.map((row) => (
          <WorkRow key={row.id} label={row.label} works={row.works} />
        ))}
      </main>
    </div>
  );
}