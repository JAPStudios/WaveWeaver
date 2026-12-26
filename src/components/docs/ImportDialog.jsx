import { useRef, useState } from "react";
import { base44 } from "@/api/base44Client";
import { extractPdfText } from "@/lib/server-fns";
import { FileText, Upload } from "lucide-react";
import { Button } from "@/components/ui/button";
import {
  Dialog,
  DialogContent,
  DialogDescription,
  DialogFooter,
  DialogHeader,
  DialogTitle,
} from "@/components/ui/dialog";

const ALLOWED_TAGS = new Set([
  "A", "B", "BLOCKQUOTE", "BR", "CAPTION", "CODE", "DIV", "EM", "H1", "H2",
  "H3", "H4", "HR", "I", "IMG", "LI", "OL", "P", "PRE", "S", "SPAN",
  "STRONG", "SUB", "SUP", "TABLE", "TBODY", "TD", "TH", "THEAD", "TR", "U", "UL",
]);

const escapeHtml = (value) =>
  String(value).replace(/[&<>"']/g, (character) => ({
    "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;", "'": "&#39;",
  })[character]);

function sanitizeHtml(source) {
  const parsed = new DOMParser().parseFromString(source, "text/html");
  parsed.querySelectorAll("script,style,iframe,object,embed,form,meta,link,base,svg,math").forEach((node) => node.remove());

  const elements = [...parsed.body.querySelectorAll("*")];
  for (const element of elements) {
    if (!ALLOWED_TAGS.has(element.tagName)) {
      element.replaceWith(...element.childNodes);
      continue;
    }
    for (const attribute of [...element.attributes]) {
      const name = attribute.name.toLowerCase();
      if (name.startsWith("on") || name === "style" || name === "srcset") {
        element.removeAttribute(attribute.name);
        continue;
      }
      if (name === "href" || name === "src") {
        const value = attribute.value.trim();
        const safe = name === "href"
          ? /^(https?:|mailto:|#)/i.test(value)
          : /^(https?:|data:image\/(png|jpeg|gif|webp);base64,)/i.test(value);
        if (!safe) element.removeAttribute(attribute.name);
      } else if (!["alt", "title", "colspan", "rowspan", "start", "value"].includes(name)) {
        element.removeAttribute(attribute.name);
      }
    }
  }
  return parsed.body.innerHTML.trim();
}

function markdownToHtml(markdown) {
  const lines = markdown.replace(/\r\n?/g, "\n").split("\n");
  const output = [];
  let paragraph = [];
  let listType = null;

  const inline = (text) => escapeHtml(text)
    .replace(/\*\*(.+?)\*\*/g, "<strong>$1</strong>")
    .replace(/\*(.+?)\*/g, "<em>$1</em>")
    .replace(/`(.+?)`/g, "<code>$1</code>")
    .replace(/\[(.+?)\]\((https?:\/\/[^\s)]+)\)/g, '<a href="$2">$1</a>');

  const flushParagraph = () => {
    if (paragraph.length) output.push(`<p>${inline(paragraph.join(" "))}</p>`);
    paragraph = [];
  };
  const closeList = () => {
    if (listType) output.push(`</${listType}>`);
    listType = null;
  };

  for (const line of lines) {
    const heading = /^(#{1,4})\s+(.+)$/.exec(line);
    const unordered = /^\s*[-*+]\s+(.+)$/.exec(line);
    const ordered = /^\s*\d+[.)]\s+(.+)$/.exec(line);
    if (!line.trim()) {
      flushParagraph();
      closeList();
    } else if (heading) {
      flushParagraph(); closeList();
      const level = heading[1].length;
      output.push(`<h${level}>${inline(heading[2])}</h${level}>`);
    } else if (unordered || ordered) {
      flushParagraph();
      const nextType = unordered ? "ul" : "ol";
      if (listType !== nextType) { closeList(); output.push(`<${nextType}>`); listType = nextType; }
      output.push(`<li>${inline((unordered || ordered)[1])}</li>`);
    } else {
      closeList();
      paragraph.push(line.trim());
    }
  }
  flushParagraph(); closeList();
  return output.join("");
}

function readZipDirectory(bytes) {
  const view = new DataView(bytes.buffer, bytes.byteOffset, bytes.byteLength);
  const lowerBound = Math.max(0, bytes.length - 65557);
  let endOffset = -1;
  for (let offset = bytes.length - 22; offset >= lowerBound; offset -= 1) {
    if (view.getUint32(offset, true) === 0x06054b50) { endOffset = offset; break; }
  }
  if (endOffset < 0) throw new Error("The EPUB or DOCX archive is not a valid ZIP file.");

  const entryCount = view.getUint16(endOffset + 10, true);
  let cursor = view.getUint32(endOffset + 16, true);
  const decoder = new TextDecoder();
  const entries = new Map();

  for (let index = 0; index < entryCount; index += 1) {
    if (view.getUint32(cursor, true) !== 0x02014b50) break;
    const method = view.getUint16(cursor + 10, true);
    const compressedSize = view.getUint32(cursor + 20, true);
    const nameLength = view.getUint16(cursor + 28, true);
    const extraLength = view.getUint16(cursor + 30, true);
    const commentLength = view.getUint16(cursor + 32, true);
    const localOffset = view.getUint32(cursor + 42, true);
    const name = decoder.decode(bytes.slice(cursor + 46, cursor + 46 + nameLength));
    if (view.getUint32(localOffset, true) !== 0x04034b50) throw new Error("The archive contains an invalid file entry.");
    const localNameLength = view.getUint16(localOffset + 26, true);
    const localExtraLength = view.getUint16(localOffset + 28, true);
    const dataStart = localOffset + 30 + localNameLength + localExtraLength;
    const compressed = bytes.slice(dataStart, dataStart + compressedSize);
    entries.set(name, { method, compressed });
    cursor += 46 + nameLength + extraLength + commentLength;
  }
  return entries;
}

async function readZipBytes(entries, path) {
  const entry = entries.get(path);
  if (!entry) return null;
  if (entry.method === 0) return entry.compressed;
  if (entry.method !== 8 || typeof DecompressionStream === "undefined") {
    throw new Error("This browser cannot decompress this document archive.");
  }
  const stream = new Blob([entry.compressed]).stream().pipeThrough(new DecompressionStream("deflate-raw"));
  return new Uint8Array(await new Response(stream).arrayBuffer());
}

async function readZipText(entries, path) {
  const bytes = await readZipBytes(entries, path);
  return bytes ? new TextDecoder().decode(bytes) : null;
}

function bytesToBase64(bytes) {
  let binary = "";
  for (let offset = 0; offset < bytes.length; offset += 0x8000) {
    binary += String.fromCharCode(...bytes.subarray(offset, offset + 0x8000));
  }
  return btoa(binary);
}

async function importEpub(file) {
  const entries = readZipDirectory(new Uint8Array(await file.arrayBuffer()));
  const container = await readZipText(entries, "META-INF/container.xml");
  if (!container) throw new Error("The EPUB is missing its package metadata.");
  const containerDoc = new DOMParser().parseFromString(container, "application/xml");
  const packagePath = containerDoc.getElementsByTagName("rootfile")[0]?.getAttribute("full-path");
  if (!packagePath) throw new Error("The EPUB package location could not be read.");
  const packageXml = await readZipText(entries, packagePath);
  if (!packageXml) throw new Error("The EPUB package file is missing.");
  const packageDoc = new DOMParser().parseFromString(packageXml, "application/xml");
  const manifest = new Map([...packageDoc.getElementsByTagName("item")].map((item) => [
    item.getAttribute("id"), item.getAttribute("href"),
  ]));
  const packageDirectory = packagePath.split("/").slice(0, -1).join("/");
  const chapters = [];
  for (const itemref of packageDoc.getElementsByTagName("itemref")) {
    const href = manifest.get(itemref.getAttribute("idref"));
    if (!href) continue;
    const resolved = new URL(href, `https://epub.invalid/${packageDirectory}/`).pathname.slice(1);
    const chapter = await readZipText(entries, decodeURIComponent(resolved));
    if (!chapter) continue;
    const parsed = new DOMParser().parseFromString(chapter, "text/html");
    const body = parsed.body?.innerHTML || parsed.documentElement?.innerHTML || "";
    if (body.trim()) chapters.push(body);
  }
  if (!chapters.length) throw new Error("No readable chapters were found in this EPUB.");
  return sanitizeHtml(chapters.join("<hr />"));
}

async function importDocx(file) {
  const entries = readZipDirectory(new Uint8Array(await file.arrayBuffer()));
  const xml = await readZipText(entries, "word/document.xml");
  if (!xml) throw new Error("The Word document does not contain readable document content.");
  const parsed = new DOMParser().parseFromString(xml, "application/xml");
  const namespace = "http://schemas.openxmlformats.org/wordprocessingml/2006/main";
  const paragraphs = [...parsed.getElementsByTagNameNS(namespace, "p")].map((paragraph) => {
    const pieces = [];
    for (const node of paragraph.getElementsByTagNameNS(namespace, "t")) pieces.push(escapeHtml(node.textContent || ""));
    for (const node of paragraph.getElementsByTagNameNS(namespace, "tab")) pieces.push("&#9;");
    for (const node of paragraph.getElementsByTagNameNS(namespace, "br")) pieces.push("<br />");
    return `<p>${pieces.join("")}</p>`;
  }).filter((paragraph) => paragraph !== "<p></p>");
  if (!paragraphs.length) throw new Error("No readable paragraphs were found in this Word document.");
  return paragraphs.join("");
}

async function importOdt(file) {
  const entries = readZipDirectory(new Uint8Array(await file.arrayBuffer()));
  const xml = await readZipText(entries, "content.xml");
  if (!xml) throw new Error("The OpenDocument file does not contain readable content.");
  const parsed = new DOMParser().parseFromString(xml, "application/xml");
  const namespace = "urn:oasis:names:tc:opendocument:xmlns:text:1.0";
  const blocks = [...parsed.getElementsByTagName("*")].filter((node) =>
    node.namespaceURI === namespace && ["h", "p"].includes(node.localName)
  );
  const content = blocks.map((block) => {
    const heading = block.localName === "h";
    const level = Math.min(6, Math.max(1, Number(block.getAttributeNS(namespace, "outline-level")) || 1));
    const tag = heading ? `h${level}` : "p";
    return `<${tag}>${escapeHtml(block.textContent || "")}</${tag}>`;
  }).filter((block) => !/<(?:p|h[1-6])><\/(?:p|h[1-6])>/.test(block));
  if (!content.length) throw new Error("No readable paragraphs were found in this OpenDocument file.");
  return content.join("");
}

async function importCbz(file) {
  const entries = readZipDirectory(new Uint8Array(await file.arrayBuffer()));
  const images = [...entries.keys()]
    .filter((path) => /\.(png|jpe?g|gif|webp)$/i.test(path) && !path.startsWith("__MACOSX/"))
    .sort((a, b) => a.localeCompare(b, undefined, { numeric: true }));
  if (!images.length) throw new Error("No comic page images were found in this CBZ archive.");
  const pages = [];
  let totalBytes = 0;
  for (const [index, path] of images.entries()) {
    const bytes = await readZipBytes(entries, path);
    if (!bytes) continue;
    totalBytes += bytes.length;
    if (totalBytes > 7 * 1024 * 1024) {
      throw new Error("This CBZ is too large to store as one editable document. Split it into smaller volumes and import each volume separately.");
    }
    const extension = path.split(".").pop().toLowerCase();
    const mime = extension === "jpg" ? "jpeg" : extension;
    pages.push(`<p><img src="data:image/${mime};base64,${bytesToBase64(bytes)}" alt="Page ${index + 1}" /></p>`);
  }
  return sanitizeHtml(pages.join(""));
}

async function readImportedFile(file) {
  const extension = file.name.split(".").pop()?.toLowerCase();
  if (file.size > 10 * 1024 * 1024) {
    throw new Error("The selected file exceeds the 10 MB import limit.");
  }
  if (["mobi", "azw", "azw3"].includes(extension)) {
    throw new Error("Kindle MOBI/AZW/AZW3 files must first be unpacked with KindleUnpack if they are non-DRM files, then imported as HTML or EPUB. KFX and DRM-protected files are not supported by this import path.");
  }
  if (extension === "pdf") {
    const { file_uri } = await base44.integrations.Core.UploadPrivateFile({ file });
    const { signed_url } = await base44.integrations.Core.CreateFileSignedUrl({ file_uri, expires_in: 300 });
    const extracted = await extractPdfText({ data: { fileUrl: signed_url, fileName: file.name } });
    const text = extracted.content.replace(/\r\n?/g, "\n").trim();
    const content = text.split(/\n{2,}/)
      .map((paragraph) => `<p>${escapeHtml(paragraph).replace(/\n/g, "<br />")}</p>`).join("");
    return { title: extracted.title, content };
  }
  if (extension === "epub") return { content: await importEpub(file) };
  if (extension === "docx") return { content: await importDocx(file) };
  if (extension === "odt") return { content: await importOdt(file) };
  if (extension === "cbz") return { content: await importCbz(file) };
  if (["html", "htm"].includes(extension)) return { content: sanitizeHtml(await file.text()) };
  if (["md", "markdown"].includes(extension)) return { content: markdownToHtml(await file.text()) };
  if (extension === "txt") {
    const content = (await file.text()).replace(/\r\n?/g, "\n").split(/\n{2,}/)
      .map((paragraph) => `<p>${escapeHtml(paragraph).replace(/\n/g, "<br />")}</p>`).join("");
    return { content };
  }
  throw new Error("Supported files: TXT, Markdown, HTML, EPUB, PDF, DOCX, ODT and CBZ.");
}

export default function ImportDialog({ open, onOpenChange, onImport }) {
  const inputRef = useRef(null);
  const [busy, setBusy] = useState(false);
  const [error, setError] = useState("");

  const chooseFile = () => {
    setError("");
    inputRef.current?.click();
  };

  const handleFile = async (event) => {
    const file = event.target.files?.[0];
    event.target.value = "";
    if (!file) return;
    setBusy(true);
    setError("");
    try {
      const imported = await readImportedFile(file);
      if (!imported.content.trim()) throw new Error("The selected file contains no readable document content.");
      const title = imported.title || file.name.replace(/\.[^.]+$/, "").replace(/[_-]+/g, " ").trim() || "Imported document";
      await onImport({ title, content: imported.content, source: "file" });
      onOpenChange(false);
    } catch (cause) {
      setError(cause?.message || "The file could not be imported.");
    } finally {
      setBusy(false);
    }
  };

  return (
    <Dialog open={open} onOpenChange={(next) => { if (!busy) onOpenChange(next); }}>
      <DialogContent className="border-[#3c4043] bg-[#282a2c] text-[#e3e3e3] sm:max-w-lg">
        <DialogHeader>
          <DialogTitle className="text-base font-medium">Import a document</DialogTitle>
          <DialogDescription className="text-[#9aa0a6]">
            Add an exported document to the WaveWeaver library.
          </DialogDescription>
        </DialogHeader>

        <input
          ref={inputRef}
          type="file"
          accept=".txt,.md,.markdown,.html,.htm,.epub,.pdf,.docx,.odt,.cbz,.mobi,.azw,.azw3"
          onChange={handleFile}
          className="hidden"
        />

        <div className="rounded-lg border border-dashed border-[#5f6368] px-5 py-7 text-center">
          <div className="mx-auto grid h-11 w-11 place-items-center rounded-full bg-[#1e1f20]">
            {busy ? <FileText className="h-5 w-5 text-[#8ab4f8]" /> : <Upload className="h-5 w-5 text-[#8ab4f8]" />}
          </div>
          <p className="mt-3 text-sm text-[#e3e3e3]">
            {busy ? "Reading document…" : "Choose a document file"}
          </p>
          <p className="mt-1 text-xs leading-relaxed text-[#9aa0a6]">
            TXT, Markdown, HTML, EPUB, PDF, DOCX, ODT and CBZ are supported. PDF text extraction uses private file storage and document-extraction credits.
          </p>
          <Button
            type="button"
            disabled={busy}
            onClick={chooseFile}
            className="mt-4 bg-[#8ab4f8] text-[#062e6f] hover:bg-[#a8c7fa]"
          >
            Browse files
          </Button>
        </div>

        <p className="text-xs leading-relaxed text-[#9aa0a6]">
          Google Docs DOCX/PDF and LibreOffice ODT files can be imported. AO3, Wattpad and Wikisource content can be imported when supplied as EPUB/PDF files. CBZ archives of comic pages can be imported. Non-DRM Kindle MOBI/AZW/AZW3 files can be converted with KindleUnpack to HTML, EPUB or PDF before import. These are file imports, not direct account connections; import only content with appropriate rights or permission.
        </p>
        {error && <p role="alert" className="text-sm text-[#f28b82]">{error}</p>}

        <DialogFooter>
          <Button variant="ghost" disabled={busy} onClick={() => onOpenChange(false)} className="text-[#c4c7c5] hover:bg-white/10 hover:text-[#e3e3e3]">
            Close
          </Button>
        </DialogFooter>
      </DialogContent>
    </Dialog>
  );
}