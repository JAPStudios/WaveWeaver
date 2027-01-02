import { createFileRoute } from "@tanstack/react-router";
import StoryInfoScreen from "@/components/story/StoryInfoScreen";

export const Route = createFileRoute("/story")({
  ssr: false,
  head: () => ({
    meta: [
      { title: "Add Story Info" },
      { name: "description", content: "Set up your story's cover, title, details and parts." },
    ],
  }),
  component: StoryPage,
});

function StoryPage() {
  return <StoryInfoScreen />;
}