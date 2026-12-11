import { createServerFn } from "@tanstack/react-start";
import { z } from "zod";
import { requireUser } from "@/lib/auth-middleware";

const PdfInput = z.object({
  fileUrl: z.string().url().max(2048),
  fileName: z.string().min(1).max(200).refine((name) => name.toLowerCase().endsWith(".pdf"), {
    message: "Only PDF files can be extracted."
  }),
});

export const extractPdfText = createServerFn({ method: "POST" })
  .middleware([requireUser])
  .validator(PdfInput)
  .handler(async ({ data, context }) => {
    const parsedUrl = new URL(data.fileUrl);
    if (parsedUrl.protocol !== "https:" || parsedUrl.hostname === "localhost" ||
        parsedUrl.hostname.endsWith(".local") || parsedUrl.hostname === "169.254.169.254" ||
        /^127\./.test(parsedUrl.hostname) || /^10\./.test(parsedUrl.hostname) ||
        /^192\.168\./.test(parsedUrl.hostname) || /^172\.(1[6-9]|2\d|3[01])\./.test(parsedUrl.hostname)) {
      throw new Error("The PDF must be uploaded to secure file storage before extraction.");
    }

    const result = await context.getBase44().asServiceRole.integrations.Core.ExtractDataFromUploadedFile({
      file_url: parsedUrl.toString(),
      json_schema: {
        type: "object",
        additionalProperties: false,
        properties: {
          title: {
            type: "string",
            maxLength: 200,
            description: "The document's original title if present; otherwise use the supplied filename."
          },
          content: {
            type: "string",
            maxLength: 100000,
            description: "Extract the document's complete readable text in original order, preserving headings and paragraph breaks. Do not summarize or omit sections. Return plain text, not HTML."
          }
        },
        required: ["title", "content"]
      }
    });

    if (result?.status !== "success") {
      throw new Error(result?.details || "Text extraction failed for this PDF.");
    }

    const extracted = Array.isArray(result.output) ? result.output[0] : result.output;
    if (!extracted || typeof extracted.content !== "string" || !extracted.content.trim()) {
      throw new Error("No readable text was extracted. Image-only PDFs may require OCR before import.");
    }

    return {
      title: typeof extracted.title === "string" && extracted.title.trim()
        ? extracted.title.trim().slice(0, 200)
        : data.fileName.replace(/\.[^.]+$/, "").slice(0, 200),
      content: extracted.content.slice(0, 100000)
    };
  });