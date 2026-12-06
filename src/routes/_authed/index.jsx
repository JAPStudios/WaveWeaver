import { useEffect, useState } from "react";
import { createFileRoute, useNavigate } from "@tanstack/react-router";
import { base44 } from "@/api/base44Client";
import { useAuth } from "@/lib/AuthContext";
import DocsTopBar from "@/components/docs/DocsTopBar";
import TemplateStrip from "@/components/docs/TemplateStrip";
import DocsList from "@/components/docs/DocsList";
import { TEMPLATES } from "@/lib/templates";
import { cn } from "@/lib/utils";

export const Route = createFileRoute("/_authed/")({
    head: () => ({
        meta: [
            { title: "WaveWeaver Docs" },
            { name: "description", content: "Write, format and keep your literature in one place." }]

    }),
    component: DocsHome
});

const stripHtml = (html) => html.replace(/<[^>]+>/g, " ").replace(/&nbsp;/g, " ");
const countWords = (text) => {
    const trimmed = (text || "").trim();
    return trimmed ? trimmed.split(/\s+/).length : 0;
};

function FilterChip({ active, onClick, children }) {
    return (
        <button
            type="button"
            onClick={onClick}
            className={cn(
                "rounded-full px-3 py-1 text-xs transition",
                active ? "bg-[#8ab4f8] text-[#062e6f]" : "text-[#c4c7c5] hover:bg-white/10"
            )}>

            {children}
        </button>);

}

function DocsHome() {
    const { user, logout } = useAuth();
    const navigate = useNavigate();
    const [query, setQuery] = useState("");
    const [filter, setFilter] = useState("all");
    const [docs, setDocs] = useState([]);
    const [loading, setLoading] = useState(true);

    const load = async () => {
        const page = await base44.entities.Document.list("-last_opened", 100);
        setDocs(page.items ?? page);
        setLoading(false);
    };

    useEffect(() => {
        load();
    }, []);

    const handleCreate = async (template = TEMPLATES[0]) => {
        const created = await base44.entities.Document.create({
            title: template.title,
            content: template.html,
            template: template.id,
            word_count: countWords(stripHtml(template.html)),
            starred: false,
            last_opened: new Date().toISOString()
        });
        navigate({ to: "/doc/$docId", params: { docId: created.id } });
    };

    const handleRename = async (id, title) => {
        setDocs((prev) => prev.map((doc) => doc.id === id ? { ...doc, title } : doc));
        await base44.entities.Document.update(id, { title });
    };

    const handleDelete = async (id) => {
        setDocs((prev) => prev.filter((doc) => doc.id !== id));
        await base44.entities.Document.delete(id);
    };

    const handleStar = async (id) => {
        const doc = docs.find((item) => item.id === id);
        const starred = !doc?.starred;
        setDocs((prev) => prev.map((item) => item.id === id ? { ...item, starred } : item));
        await base44.entities.Document.update(id, { starred });
    };

    const search = query.trim().toLowerCase();
    const visible = docs.
        filter((doc) => filter === "starred" ? doc.starred : true).
        filter((doc) => search ? (doc.title || "").toLowerCase().includes(search) : true);

    return (
        <div className="min-h-screen bg-[#131314] hidden">
            <DocsTopBar
                query={query}
                onQueryChange={setQuery}
                user={user}
                onSignOut={() => logout()}
                onNewDocument={() => handleCreate(TEMPLATES[0])} />


            <main className="mx-auto w-full max-w-[1120px] px-4 pb-24 sm:px-8 hidden">
                <section className="pt-8">
                    <h1 className="mb-4 text-sm font-medium text-[#e3e3e3] hidden">Start a new document</h1>
                    <TemplateStrip onCreate={handleCreate} />
                </section>

                <section className="mt-10">
                    <div className="flex flex-wrap items-center justify-between gap-3">
                        <h2 className="text-base text-[#e3e3e3]">
                            {search ? "Search results" : filter === "starred" ? "Starred documents" : "Recent documents"}
                        </h2>
                        <div className="flex items-center gap-1 rounded-full bg-[#1e1f20] p-1">
                            <FilterChip active={filter === "all"} onClick={() => setFilter("all")}>
                                All
                            </FilterChip>
                            <FilterChip active={filter === "starred"} onClick={() => setFilter("starred")}>
                                Starred
                            </FilterChip>
                        </div>
                    </div>

                    {loading ?
                        <div className="mt-4 space-y-2">
                            {[0, 1, 2, 3].map((i) =>
                                <div key={i} className="h-12 animate-pulse rounded-lg bg-[#1e1f20]" />
                            )}
                        </div> :

                        <DocsList
                            docs={visible}
                            emptyLabel={search ? "No documents match your search" : "No documents yet"}
                            onCreate={() => handleCreate(TEMPLATES[0])}
                            onOpen={(doc) => navigate({ to: "/doc/$docId", params: { docId: doc.id } })}
                            onRename={handleRename}
                            onDelete={handleDelete}
                            onStar={handleStar} />

                    }
                </section>
            </main>
        </div>);

}