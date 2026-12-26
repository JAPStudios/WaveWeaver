import { useCallback, useEffect, useRef, useState } from "react";
import { createFileRoute, Link, useNavigate } from "@tanstack/react-router";
import { base44 } from "@/api/base44Client";
import { useAuth } from "@/lib/AuthContext";
import EditorHeader from "@/components/editor/EditorHeader";
import MenuBar from "@/components/editor/MenuBar";
import EditorToolbar from "@/components/editor/EditorToolbar";
import EditorDialogs from "@/components/editor/EditorDialogs";
import RulerBar from "@/components/editor/RulerBar";

export const Route = createFileRoute("/_authed/doc/$docId")({
    ssr: false,
    head: () => ({ meta: [{ title: "Document – WaveWeaver Docs" }] }),
    component: DocumentPage,
});

function DocumentPage() {
    const { docId } = Route.useParams();
    const navigate = useNavigate();
    const { user, logout } = useAuth();

    const editorRef = useRef(null);
    const savedRange = useRef(null);
    const pending = useRef({});
    const timer = useRef(null);
    const contentLoaded = useRef(false);

    const [doc, setDoc] = useState(null);
    const [title, setTitle] = useState("");
    const [stats, setStats] = useState({ words: 0, chars: 0 });
    const [status, setStatus] = useState("saved");
    const [loading, setLoading] = useState(true);
    const [missing, setMissing] = useState(false);
    const [dialog, setDialog] = useState(null);
    const [showRuler, setShowRuler] = useState(true);
    const [zoom, setZoom] = useState(1);

    const flush = useCallback(async () => {
        const payload = { ...pending.current };
        if (!Object.keys(payload).length) return true;
        pending.current = {};
        try {
            await base44.entities.Document.update(docId, payload);
            setStatus(Object.keys(pending.current).length ? "saving" : "saved");
            return true;
        } catch {
            pending.current = { ...payload, ...pending.current };
            setStatus("error");
            return false;
        }
    }, [docId]);

    const queueSave = useCallback(
        (patch) => {
            pending.current = { ...pending.current, ...patch };
            setStatus("saving");
            clearTimeout(timer.current);
            timer.current = setTimeout(flush, 700);
        },
        [flush]
    );

    const computeStats = useCallback(() => {
        const text = editorRef.current?.innerText || "";
        const trimmed = text.trim();
        return {
            words: trimmed ? trimmed.split(/\s+/).length : 0,
            chars: text.replace(/\n/g, "").length,
        };
    }, []);

    const handleInput = useCallback(() => {
        const el = editorRef.current;
        if (!el) return;
        const next = computeStats();
        setStats(next);
        queueSave({ content: el.innerHTML, word_count: next.words });
    }, [computeStats, queueSave]);

    useEffect(() => {
        let alive = true;
        clearTimeout(timer.current);
        pending.current = {};
        contentLoaded.current = false;
        if (editorRef.current) editorRef.current.innerHTML = "";
        setDoc(null);
        setMissing(false);
        setLoading(true);
        base44.entities.Document.get(docId)
            .then((found) => {
                if (!alive) return;
                setDoc(found);
                setTitle(found.title || "Untitled document");
                setStats({ words: found.word_count || 0, chars: 0 });
                setLoading(false);
                base44.entities.Document.update(docId, { last_opened: new Date().toISOString() }).catch(() => { });
            })
            .catch(() => {
                if (alive) {
                    setMissing(true);
                    setLoading(false);
                }
            });
        return () => {
            alive = false;
        };
    }, [docId]);

    useEffect(() => {
        if (doc && doc.id === docId && editorRef.current && !contentLoaded.current) {
            editorRef.current.innerHTML = doc.content || "";
            contentLoaded.current = true;
            setStats(computeStats());
        }
    }, [doc, computeStats]);

    useEffect(() => {
        const onSelectionChange = () => {
            const sel = window.getSelection();
            if (sel && sel.rangeCount > 0 && editorRef.current?.contains(sel.anchorNode)) {
                savedRange.current = sel.getRangeAt(0).cloneRange();
            }
        };
        document.addEventListener("selectionchange", onSelectionChange);
        return () => document.removeEventListener("selectionchange", onSelectionChange);
    }, []);

    useEffect(
        () => () => {
            clearTimeout(timer.current);
            const payload = pending.current;
            pending.current = {};
            if (Object.keys(payload).length) {
                base44.entities.Document.update(docId, payload).catch(() => { });
            }
        },
        [docId]
    );

    const focusEditor = useCallback(() => {
        const el = editorRef.current;
        if (!el) return;
        el.focus();
        const range = savedRange.current;
        if (range) {
            const sel = window.getSelection();
            sel.removeAllRanges();
            sel.addRange(range);
        }
    }, []);

    const exec = useCallback(
        (command, value = null) => {
            if (!editorRef.current) return;
            focusEditor();
            document.execCommand(command, false, value);
            handleInput();
        },
        [focusEditor, handleInput]
    );

    const setBlock = useCallback((tag) => exec("formatBlock", `<${tag}>`), [exec]);
    const setFontFamily = useCallback((family) => exec("fontName", family), [exec]);

    const setFontSize = useCallback(
        (px) => {
            const el = editorRef.current;
            if (!el) return;
            focusEditor();
            document.execCommand("styleWithCSS", false, true);
            document.execCommand("fontSize", false, "7");
            el.querySelectorAll('font[size="7"]').forEach((node) => {
                const span = document.createElement("span");
                span.style.fontSize = `${px}px`;
                span.innerHTML = node.innerHTML;
                node.replaceWith(span);
            });
            el.querySelectorAll('span[style*="xxx-large"]').forEach((node) => {
                node.style.fontSize = `${px}px`;
            });
            handleInput();
        },
        [focusEditor, handleInput]
    );

    const handleTitleChange = (value) => {
        setTitle(value);
        queueSave({ title: value });
    };

    const handleToggleStar = () => {
        const next = !doc?.starred;
        setDoc((prev) => (prev ? { ...prev, starred: next } : prev));
        queueSave({ starred: next });
    };

    const newDocument = async () => {
        await flush();
        const created = await base44.entities.Document.create({
            title: "Untitled document",
            content: "",
            word_count: 0,
            starred: false,
            last_opened: new Date().toISOString(),
        });
        navigate({ to: "/doc/$docId", params: { docId: created.id } });
    };

    const duplicateDocument = async () => {
        await flush();
        const created = await base44.entities.Document.create({
            title: `${title || "Untitled document"} (copy)`,
            content: editorRef.current?.innerHTML || "",
            word_count: stats.words,
            starred: false,
            last_opened: new Date().toISOString(),
        });
        navigate({ to: "/doc/$docId", params: { docId: created.id } });
    };

    const downloadTxt = () => {
        const text = (title || "Untitled document") + "\n\n" + (editorRef.current?.innerText || "");
        const blob = new Blob([text], { type: "text/plain;charset=utf-8" });
        const url = URL.createObjectURL(blob);
        const link = document.createElement("a");
        link.href = url;
        link.download = (title || "document").replace(/[\\/:*?"<>|]/g, "-") + ".txt";
        link.click();
        window.setTimeout(() => URL.revokeObjectURL(url), 1000);
    };

    const downloadHtml = () => {
        const documentTitle = title || "Untitled document";
        const parsed = new DOMParser().parseFromString(editorRef.current?.innerHTML || "", "text/html");
        parsed.querySelectorAll("script, iframe, object, embed, form, svg, math").forEach((node) => node.remove());
        for (const element of parsed.body.querySelectorAll("*")) {
            for (const attribute of [...element.attributes]) {
                const name = attribute.name.toLowerCase();
                if (name.startsWith("on")) element.removeAttribute(attribute.name);
                else if (["href", "src", "xlink:href"].includes(name) && /^javascript:/i.test(attribute.value.trim())) {
                    element.removeAttribute(attribute.name);
                }
            }
        }
        const escapeHtml = (value) => String(value).replace(/[&<>"']/g, (character) => ({
            "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;", "'": "&#39;",
        })[character]);
        const html = [
            "<!doctype html>",
            '<html lang="en">',
            "<head>",
            '<meta charset="utf-8">',
            '<meta name="viewport" content="width=device-width, initial-scale=1">',
            "<title>" + escapeHtml(documentTitle) + "</title>",
            "<style>",
            "body{margin:0;padding:40px 20px;background:#fff;color:#222;font:16px/1.65 Georgia,serif}",
            "main{max-width:760px;margin:0 auto}",
            "h1{font-size:1.8rem;line-height:1.25;margin:0 0 2rem}",
            "img{max-width:100%;height:auto}",
            "table{border-collapse:collapse;max-width:100%}",
            "td,th{border:1px solid #999;padding:.35rem .55rem}",
            "</style>",
            "</head>",
            "<body>",
            "<main>",
            "<h1>" + escapeHtml(documentTitle) + "</h1>",
            parsed.body.innerHTML,
            "</main>",
            "</body>",
            "</html>",
        ].join("\n");
        const blob = new Blob([html], { type: "text/html;charset=utf-8" });
        const url = URL.createObjectURL(blob);
        const link = document.createElement("a");
        link.href = url;
        link.download = documentTitle.replace(/[\\/:*?"<>|]/g, "-") + ".html";
        link.click();
        window.setTimeout(() => URL.revokeObjectURL(url), 1000);
    };

    const deleteDocument = async () => {
        clearTimeout(timer.current);
        pending.current = {};
        await base44.entities.Document.delete(docId);
        navigate({ to: "/" });
    };

    const toggleFullscreen = () => {
        if (document.fullscreenElement) document.exitFullscreen();
        else document.documentElement.requestFullscreen?.();
    };

    const api = {
        exec,
        setDialog,
        newDocument,
        duplicateDocument,
        downloadTxt,
        downloadHtml,
        toggleFullscreen,
        toggleRuler: () => setShowRuler((value) => !value),
    };

    if (loading) {
        return (
            <div className="flex h-screen flex-col bg-[#131314]">
                <div className="h-14 border-b border-[#2f3033] bg-[#1e1f20]" />
                <div className="flex flex-1 justify-center p-6 sm:p-10">
                    <div className="h-full max-h-[900px] w-full max-w-[816px] animate-pulse rounded bg-[#1e1f20]" />
                </div>
            </div>
        );
    }

    if (missing) {
        return (
            <div className="flex min-h-screen flex-col items-center justify-center gap-3 bg-[#131314] px-6 text-center">
                <p className="text-lg text-[#e3e3e3]">This document isn’t available</p>
                <p className="max-w-sm text-sm text-[#9aa0a6]">
                    It may have been deleted, or it belongs to another account.
                </p>
                <Link
                    to="/"
                    className="mt-3 rounded-full bg-[#8ab4f8] px-5 py-2 text-sm font-medium text-[#062e6f] transition hover:bg-[#a8c7fa]"
                >
                    Back to Docs
                </Link>
            </div>
        );
    }

    return (
        <div className="editor-shell flex h-screen flex-col overflow-hidden bg-[#131314]">
            <div className="shrink-0 print-hide">
                <EditorHeader
                    title={title}
                    onTitleChange={handleTitleChange}
                    status={status}
                    onRetrySave={flush}
                    user={user}
                    starred={!!doc?.starred}
                    onToggleStar={handleToggleStar}
                    onShare={() => setDialog("share")}
                    onSignOut={() => logout()}
                />
                <MenuBar api={api} showRuler={showRuler} />
                <EditorToolbar
                    exec={exec}
                    setBlock={setBlock}
                    setFontFamily={setFontFamily}
                    setFontSize={setFontSize}
                    zoom={zoom}
                    setZoom={setZoom}
                    onPrint={() => window.print()}
                    onWordCount={() => setDialog("wordcount")}
                    editorRef={editorRef}
                    focusEditor={focusEditor}
                />
            </div>

            <div className="editor-scroll flex-1 overflow-auto px-2 pb-16 pt-4 sm:px-6">
                <div className="mx-auto" style={{ width: "min(816px, 100%)", zoom }}>
                    {showRuler && <RulerBar />}
                    <div className="print-area min-h-[1056px] bg-[#1f1f1f] px-6 py-10 shadow-[0_2px_12px_rgba(0,0,0,0.6)] sm:px-[96px] sm:py-[88px]">
                        <div
                            ref={editorRef}
                            contentEditable
                            suppressContentEditableWarning
                            spellCheck
                            onInput={handleInput}
                            data-placeholder="Start writing…"
                            className="doc-editor min-h-[880px] outline-none"
                            style={{ fontFamily: "Arial, Helvetica, sans-serif", fontSize: "15px", lineHeight: 1.65, color: "#e3e3e3" }}
                        />
                    </div>
                </div>
            </div>

            <div className="print-hide flex h-8 shrink-0 items-center justify-between border-t border-[#2f3033] bg-[#1e1f20] px-3 text-[11px] text-[#9aa0a6]">
                <span>WaveWeaver Docs</span>
                <button
                    type="button"
                    onClick={() => setDialog("wordcount")}
                    className="rounded px-2 py-0.5 transition hover:bg-white/10 hover:text-[#e3e3e3]"
                >
                    {stats.words} {stats.words === 1 ? "word" : "words"}
                </button>
            </div>

            <EditorDialogs
                mode={dialog}
                onClose={() => setDialog(null)}
                words={stats.words}
                characters={stats.chars}
                title={title}
                onDelete={deleteDocument}
            />
        </div>
    );
}