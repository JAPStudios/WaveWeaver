import { useEffect, useRef, useState } from "react";
import {
    AlignCenter,
    AlignLeft,
    AlignRight,
    Bold,
    IndentDecrease,
    IndentIncrease,
    Italic,
    Link2,
    List,
    ListOrdered,
    Printer,
    Redo2,
    RemoveFormatting,
    Underline,
    Undo2,
} from "lucide-react";
import { cn } from "@/lib/utils";
import { Button } from "@/components/ui/button";
import {
    Dialog,
    DialogContent,
    DialogFooter,
    DialogHeader,
    DialogTitle,
} from "@/components/ui/dialog";
import { Input } from "@/components/ui/input";
import ColorPicker from "./ColorPicker";

const BLOCKS = [
    { value: "p", label: "Normal text" },
    { value: "h1", label: "Title" },
    { value: "h2", label: "Heading 1" },
    { value: "h3", label: "Heading 2" },
];

const FONTS = ["Arial", "Roboto", "Georgia", "Times New Roman", "Courier New", "Verdana"];
const SIZES = [8, 9, 10, 11, 12, 14, 18, 24, 30, 36, 48, 60, 72, 96];
const ZOOMS = [0.75, 0.9, 1, 1.25, 1.5];
const TEXT_COLORS = ["#e3e3e3", "#9aa0a6", "#f28b82", "#fdd663", "#81c995", "#8ab4f8", "#c58af9", "#131314"];
const HIGHLIGHTS = ["#fdd663", "#81c995", "#8ab4f8", "#f28b82", "#c58af9", "#ffffff", "#3c4043", "#1f1f1f"];

function ToolButton({ onClick, active, label, children }) {
    return (
        <button
            type="button"
            aria-label={label}
            title={label}
            onMouseDown={(e) => e.preventDefault()}
            onClick={onClick}
            className={cn(
                "grid h-8 w-8 shrink-0 place-items-center rounded text-[#c4c7c5] transition hover:bg-white/10",
                active && "bg-[#3c4043] text-[#e3e3e3]"
            )}
        >
            {children}
        </button>
    );
}

const Divider = () => <span className="mx-1 h-5 w-px shrink-0 bg-[#3c4043]" />;

const selectClass =
    "h-8 shrink-0 rounded bg-transparent px-1 text-[13px] text-[#e3e3e3] outline-none transition hover:bg-white/10 focus:bg-[#3c4043]";

export default function EditorToolbar({
    exec,
    setBlock,
    setFontFamily,
    setFontSize,
    zoom,
    setZoom,
    onPrint,
    onWordCount,
    editorRef,
    focusEditor,
}) {
    const [format, setFormat] = useState({ bold: false, italic: false, underline: false, ul: false, ol: false, align: "left" });
    const [block, setBlockValue] = useState("p");
    const [font, setFont] = useState("Arial");
    const [size, setSize] = useState(11);
    const [linkOpen, setLinkOpen] = useState(false);
    const [url, setUrl] = useState("");
    const savedRange = useRef(null);

    useEffect(() => {
        const update = () => {
            try {
                setFormat({
                    bold: document.queryCommandState("bold"),
                    italic: document.queryCommandState("italic"),
                    underline: document.queryCommandState("underline"),
                    ul: document.queryCommandState("insertUnorderedList"),
                    ol: document.queryCommandState("insertOrderedList"),
                    align: document.queryCommandState("justifyCenter")
                        ? "center"
                        : document.queryCommandState("justifyRight")
                            ? "right"
                            : "left",
                });
            } catch {
                /* selection not in editor */
            }
        };
        document.addEventListener("selectionchange", update);
        return () => document.removeEventListener("selectionchange", update);
    }, []);

    const openLink = () => {
        const sel = window.getSelection();
        savedRange.current = sel && sel.rangeCount > 0 ? sel.getRangeAt(0).cloneRange() : null;
        setUrl("");
        setLinkOpen(true);
    };

    const applyLink = () => {
        focusEditor();
        const sel = window.getSelection();
        if (savedRange.current) {
            sel.removeAllRanges();
            sel.addRange(savedRange.current);
        }
        if (url.trim()) exec("createLink", url.trim());
        else exec("unlink");
        setLinkOpen(false);
    };

    return (
        <div className="flex items-center gap-0.5 overflow-x-auto bg-[#1e1f20] px-2 py-1">
            <ToolButton label="Undo" onClick={() => exec("undo")}>
                <Undo2 className="h-4 w-4" />
            </ToolButton>
            <ToolButton label="Redo" onClick={() => exec("redo")}>
                <Redo2 className="h-4 w-4" />
            </ToolButton>
            <ToolButton label="Print" onClick={onPrint}>
                <Printer className="h-4 w-4" />
            </ToolButton>

            <Divider />

            <select
                aria-label="Zoom"
                value={zoom}
                onChange={(e) => setZoom(Number(e.target.value))}
                className={selectClass}
            >
                {ZOOMS.map((value) => (
                    <option key={value} value={value} className="bg-[#282a2c]">
                        {Math.round(value * 100)}%
                    </option>
                ))}
            </select>

            <Divider />

            <select
                aria-label="Paragraph style"
                value={block}
                onChange={(e) => {
                    setBlockValue(e.target.value);
                    setBlock(e.target.value);
                }}
                className={cn(selectClass, "w-[124px]")}
            >
                {BLOCKS.map((option) => (
                    <option key={option.value} value={option.value} className="bg-[#282a2c]">
                        {option.label}
                    </option>
                ))}
            </select>

            <select
                aria-label="Font"
                value={font}
                onChange={(e) => {
                    setFont(e.target.value);
                    setFontFamily(e.target.value);
                }}
                className={cn(selectClass, "w-[104px]")}
            >
                {FONTS.map((name) => (
                    <option key={name} value={name} className="bg-[#282a2c]">
                        {name}
                    </option>
                ))}
            </select>

            <select
                aria-label="Font size"
                value={size}
                onChange={(e) => {
                    const next = Number(e.target.value);
                    setSize(next);
                    setFontSize(next);
                }}
                className={selectClass}
            >
                {SIZES.map((value) => (
                    <option key={value} value={value} className="bg-[#282a2c]">
                        {value}
                    </option>
                ))}
            </select>

            <Divider />

            <ToolButton label="Bold" active={format.bold} onClick={() => exec("bold")}>
                <Bold className="h-4 w-4" />
            </ToolButton>
            <ToolButton label="Italic" active={format.italic} onClick={() => exec("italic")}>
                <Italic className="h-4 w-4" />
            </ToolButton>
            <ToolButton label="Underline" active={format.underline} onClick={() => exec("underline")}>
                <Underline className="h-4 w-4" />
            </ToolButton>

            <ColorPicker
                label="Text color"
                colors={TEXT_COLORS}
                onPick={(color) => exec("foreColor", color)}
                icon={
                    <span className="flex flex-col items-center leading-none">
                        <span className="text-[13px] font-semibold">A</span>
                        <span className="mt-0.5 h-[3px] w-4 rounded-sm bg-[#e3e3e3]" />
                    </span>
                }
            />
            <ColorPicker
                label="Highlight color"
                colors={HIGHLIGHTS}
                onPick={(color) => exec("hiliteColor", color)}
                icon={
                    <span className="flex flex-col items-center leading-none">
                        <span className="text-[12px] font-semibold">A</span>
                        <span className="mt-0.5 h-[3px] w-4 rounded-sm bg-[#fdd663]" />
                    </span>
                }
            />

            <Divider />

            <ToolButton label="Insert link" onClick={openLink}>
                <Link2 className="h-4 w-4" />
            </ToolButton>

            <Divider />

            <ToolButton label="Align left" active={format.align === "left"} onClick={() => exec("justifyLeft")}>
                <AlignLeft className="h-4 w-4" />
            </ToolButton>
            <ToolButton label="Align centre" active={format.align === "center"} onClick={() => exec("justifyCenter")}>
                <AlignCenter className="h-4 w-4" />
            </ToolButton>
            <ToolButton label="Align right" active={format.align === "right"} onClick={() => exec("justifyRight")}>
                <AlignRight className="h-4 w-4" />
            </ToolButton>

            <Divider />

            <ToolButton label="Bulleted list" active={format.ul} onClick={() => exec("insertUnorderedList")}>
                <List className="h-4 w-4" />
            </ToolButton>
            <ToolButton label="Numbered list" active={format.ol} onClick={() => exec("insertOrderedList")}>
                <ListOrdered className="h-4 w-4" />
            </ToolButton>

            <Divider />

            <ToolButton label="Decrease indent" onClick={() => exec("outdent")}>
                <IndentDecrease className="h-4 w-4" />
            </ToolButton>
            <ToolButton label="Increase indent" onClick={() => exec("indent")}>
                <IndentIncrease className="h-4 w-4" />
            </ToolButton>

            <Divider />

            <ToolButton label="Clear formatting" onClick={() => exec("removeFormat")}>
                <RemoveFormatting className="h-4 w-4" />
            </ToolButton>
            <ToolButton label="Word count" onClick={onWordCount}>
                <span className="text-[11px] font-medium">123</span>
            </ToolButton>

            <Dialog open={linkOpen} onOpenChange={setLinkOpen}>
                <DialogContent className="border-[#3c4043] bg-[#282a2c] text-[#e3e3e3] sm:max-w-md">
                    <DialogHeader>
                        <DialogTitle className="text-base font-medium">Link</DialogTitle>
                    </DialogHeader>
                    <Input
                        autoFocus
                        value={url}
                        onChange={(e) => setUrl(e.target.value)}
                        onKeyDown={(e) => e.key === "Enter" && applyLink()}
                        placeholder="Paste a link"
                        className="border-[#3c4043] bg-[#1e1f20] text-[#e3e3e3] placeholder:text-[#9aa0a6] focus-visible:ring-[#8ab4f8]"
                    />
                    <DialogFooter>
                        <Button
                            variant="ghost"
                            onClick={() => setLinkOpen(false)}
                            className="text-[#c4c7c5] hover:bg-white/10 hover:text-[#e3e3e3]"
                        >
                            Cancel
                        </Button>
                        <Button onClick={applyLink} className="bg-[#8ab4f8] text-[#062e6f] hover:bg-[#a8c7fa]">
                            Apply
                        </Button>
                    </DialogFooter>
                </DialogContent>
            </Dialog>
        </div>
    );
}