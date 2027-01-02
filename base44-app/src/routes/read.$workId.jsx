import { createFileRoute } from "@tanstack/react-router";
import WorkDetail from "@/components/read/WorkDetail";

export const Route = createFileRoute("/read/$workId")({
  ssr: false,
  head: () => ({
    meta: [{ title: "Read — WaveWeaver" }],
  }),
  component: ReadPage,
});

function ReadPage() {
  const { workId } = Route.useParams();
  return <WorkDetail workId={workId} />;
}