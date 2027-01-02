import { createFileRoute } from "@tanstack/react-router";
import HomeScreen from "@/components/home/HomeScreen";

export const Route = createFileRoute("/")({
  ssr: false,
  head: () => ({
    meta: [
      { title: "WaveWeaver — Read and publish stories" },
      { name: "description", content: "Browse classic literature and stories published on WaveWeaver." },
    ],
  }),
  component: Home,
});

function Home() {
  return <HomeScreen />;
}