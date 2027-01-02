import { Check, ChevronRight } from "lucide-react";
import {
    DropdownMenu,
    DropdownMenuContent,
    DropdownMenuItem,
    DropdownMenuSeparator,
    DropdownMenuShortcut,
    DropdownMenuTrigger,
} from "@/components/ui/dropdown-menu";
import { cn } from "@/lib/utils";

function Menu({ label, children }) {
    return (
        <DropdownMenu>
            <DropdownMenuTrigger asChild>
                <button
                    type="button"
                    className="shrink-0 rounded px-2.5 py-1 text-[13px] text-[#e3e3e3] transition hover:bg-white/10 data-[state=open]:bg-white/10"
                >
                    {label}
                </button>
            </DropdownMenuTrigger>
            <DropdownMenuContent align="start" className="w-60 border-[#3c4043] bg-[#282a2c] text-[#e3e3e3]">
                {children}
            </DropdownMenuContent>
        </DropdownMenu>
    );
}

function Item({ onSelect, shortcut, danger, children }) {
    return (
        <DropdownMenuItem
            onSelect={onSelect}
            className={cn(
                "gap-2 focus:bg-[#3c4043]",
                danger ? "text-[#f28b82] focus:text-[#f28b82]" : "focus:text-[#e3e3e3]"
            )}
        >
            <span className="flex-1 truncate">{children}</span>
            {shortcut && <DropdownMenuShortcut className="ml-2 text-[11px] tracking-normal">{shortcut}</DropdownMenuShortcut>}
        </DropdownMenuItem>
    );
}

export default function MenuBar({ api, showRuler }) {
    return (
        <div className="flex items-center gap-0.5 overflow-x-auto border-b border-[#2f3033] bg-[#1e1f20] px-2 pb-1">
            <Menu label="File">
                <Item onSelect={api.newDocument}>New document</Item>
                <Item onSelect={api.duplicateDocument}>Make a copy</Item>
                <Item onSelect={api.downloadTxt} shortcut=".txt">
                    Download as plain text
                </Item>
                <Item onSelect={api.downloadHtml} shortcut=".html">
                    Download as HTML
                </Item>
                <DropdownMenuSeparator className="bg-[#3c4043]" />
                <Item onSelect={() => api.setDialog("delete")} danger>
                    Delete document
                </Item>
            </Menu>

            <Menu label="Edit">
                <Item onSelect={() => api.exec("undo")} shortcut="Ctrl Z">
                    Undo
                </Item>
                <Item onSelect={() => api.exec("redo")} shortcut="Ctrl Y">
                    Redo
                </Item>
                <DropdownMenuSeparator className="bg-[#3c4043]" />
                <Item onSelect={() => api.exec("selectAll")} shortcut="Ctrl A">
                    Select all
                </Item>
            </Menu>

            <Menu label="View">
                <Item onSelect={api.toggleRuler}>
                    <span className="flex items-center gap-2">
                        <Check className={cn("h-4 w-4", showRuler ? "opacity-100" : "opacity-0")} />
                        Show ruler
                    </span>
                </Item>
                <Item onSelect={api.toggleFullscreen} shortcut="F11">
                    Full screen
                </Item>
            </Menu>

            <Menu label="Insert">
                <Item onSelect={() => api.exec("insertHorizontalRule")}>Horizontal line</Item>
                <Item onSelect={() => api.exec("insertText", new Date().toLocaleDateString("en-US", { month: "long", day: "numeric", year: "numeric" }))}>
                    Date
                </Item>
                <Item onSelect={() => api.setDialog("wordcount")}>Word count</Item>
            </Menu>

            <Menu label="Format">
                <Item onSelect={() => api.exec("bold")} shortcut="Ctrl B">
                    Bold
                </Item>
                <Item onSelect={() => api.exec("italic")} shortcut="Ctrl I">
                    Italic
                </Item>
                <Item onSelect={() => api.exec("underline")} shortcut="Ctrl U">
                    Underline
                </Item>
                <DropdownMenuSeparator className="bg-[#3c4043]" />
                <Item onSelect={() => api.exec("justifyLeft")}>Align left</Item>
                <Item onSelect={() => api.exec("justifyCenter")}>Align centre</Item>
                <Item onSelect={() => api.exec("justifyRight")}>Align right</Item>
                <DropdownMenuSeparator className="bg-[#3c4043]" />
                <Item onSelect={() => api.exec("removeFormat")}>
                    <span className="flex items-center gap-2">
                        <ChevronRight className="h-3.5 w-3.5" />
                        Clear formatting
                    </span>
                </Item>
            </Menu>

            <Menu label="Tools">
                <Item onSelect={() => api.setDialog("wordcount")} shortcut="Ctrl Shift C">
                    Word count
                </Item>
            </Menu>

            <Menu label="Help">
                <Item onSelect={() => api.setDialog("shortcuts")}>Keyboard shortcuts</Item>
                <Item onSelect={() => api.setDialog("about")}>About WaveWeaver Docs</Item>
            </Menu>
        </div>
    );
}