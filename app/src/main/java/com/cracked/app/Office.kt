package com.cracked.app

import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream

/** Minimal .docx and .xlsx writers, so the app needs no extra libraries. */
object Office {

    internal const val XML = "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>"

    internal fun zip(entries: List<Pair<String, ByteArray>>): ByteArray {
        val out = ByteArrayOutputStream()
        ZipOutputStream(out).use { z ->
            for ((name, bytes) in entries) {
                z.putNextEntry(ZipEntry(name))
                z.write(bytes)
                z.closeEntry()
            }
        }
        return out.toByteArray()
    }

    internal fun esc(s: String): String {
        val sb = StringBuilder()
        for (ch in s) {
            when {
                ch == '&' -> sb.append("&amp;")
                ch == '<' -> sb.append("&lt;")
                ch == '>' -> sb.append("&gt;")
                ch == '"' -> sb.append("&quot;")
                ch.code < 32 && ch != '\n' && ch != '\t' -> {}
                else -> sb.append(ch)
            }
        }
        return sb.toString()
    }

    private fun bytes(s: String) = s.toByteArray(Charsets.UTF_8)

    // ---- DOCX ------------------------------------------------------------

    /** One image per page. [sizes] holds (width, height) of each PNG in pixels. */
    fun docxWithImages(pngs: List<ByteArray>, sizes: List<Pair<Int, Int>>, landscape: Boolean): ByteArray {
        val maxW = if (landscape) 9_000_000L else 6_600_000L
        val maxH = if (landscape) 6_200_000L else 9_300_000L
        val body = StringBuilder()
        val rels = StringBuilder()
        for (i in pngs.indices) {
            val (pw, ph) = sizes[i]
            var cx = maxW
            var cy = maxW * ph / pw
            if (cy > maxH) {
                cy = maxH
                cx = maxH * pw / ph
            }
            val rid = "rId${i + 1}"
            rels.append(
                "<Relationship Id=\"$rid\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/image\" Target=\"media/image${i + 1}.png\"/>"
            )
            val pageBreak = if (i > 0) "<w:pageBreakBefore/>" else ""
            body.append(
                "<w:p><w:pPr>$pageBreak<w:spacing w:before=\"0\" w:after=\"0\"/></w:pPr><w:r><w:drawing>" +
                    "<wp:inline distT=\"0\" distB=\"0\" distL=\"0\" distR=\"0\"><wp:extent cx=\"$cx\" cy=\"$cy\"/>" +
                    "<wp:docPr id=\"${i + 1}\" name=\"Picture ${i + 1}\"/>" +
                    "<a:graphic xmlns:a=\"http://schemas.openxmlformats.org/drawingml/2006/main\">" +
                    "<a:graphicData uri=\"http://schemas.openxmlformats.org/drawingml/2006/picture\">" +
                    "<pic:pic xmlns:pic=\"http://schemas.openxmlformats.org/drawingml/2006/picture\">" +
                    "<pic:nvPicPr><pic:cNvPr id=\"${i + 1}\" name=\"image${i + 1}.png\"/><pic:cNvPicPr/></pic:nvPicPr>" +
                    "<pic:blipFill><a:blip r:embed=\"$rid\"/><a:stretch><a:fillRect/></a:stretch></pic:blipFill>" +
                    "<pic:spPr><a:xfrm><a:off x=\"0\" y=\"0\"/><a:ext cx=\"$cx\" cy=\"$cy\"/></a:xfrm>" +
                    "<a:prstGeom prst=\"rect\"><a:avLst/></a:prstGeom></pic:spPr></pic:pic>" +
                    "</a:graphicData></a:graphic></wp:inline></w:drawing></w:r></w:p>"
            )
        }
        val pgSz = if (landscape) "<w:pgSz w:w=\"16838\" w:h=\"11906\" w:orient=\"landscape\"/>"
        else "<w:pgSz w:w=\"11906\" w:h=\"16838\"/>"
        val document = XML +
            "<w:document xmlns:w=\"http://schemas.openxmlformats.org/wordprocessingml/2006/main\" " +
            "xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" " +
            "xmlns:wp=\"http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing\">" +
            "<w:body>$body<w:sectPr>$pgSz" +
            "<w:pgMar w:top=\"720\" w:right=\"720\" w:bottom=\"720\" w:left=\"720\" w:header=\"0\" w:footer=\"0\" w:gutter=\"0\"/>" +
            "</w:sectPr></w:body></w:document>"
        val contentTypes = XML +
            "<Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\">" +
            "<Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/>" +
            "<Default Extension=\"xml\" ContentType=\"application/xml\"/>" +
            "<Default Extension=\"png\" ContentType=\"image/png\"/>" +
            "<Override PartName=\"/word/document.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.wordprocessingml.document.main+xml\"/>" +
            "</Types>"
        val rootRels = XML +
            "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">" +
            "<Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument\" Target=\"word/document.xml\"/>" +
            "</Relationships>"
        val docRels = XML +
            "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">$rels</Relationships>"

        val entries = mutableListOf<Pair<String, ByteArray>>()
        entries.add("[Content_Types].xml" to bytes(contentTypes))
        entries.add("_rels/.rels" to bytes(rootRels))
        entries.add("word/document.xml" to bytes(document))
        entries.add("word/_rels/document.xml.rels" to bytes(docRels))
        for (i in pngs.indices) entries.add("word/media/image${i + 1}.png" to pngs[i])
        return zip(entries)
    }

    /** Pulls the plain text out of a .docx the user imported. */
    fun docxText(data: ByteArray): String {
        ZipInputStream(ByteArrayInputStream(data)).use { z ->
            var entry = z.nextEntry
            while (entry != null) {
                if (entry.name == "word/document.xml") {
                    val xml = z.readBytes().toString(Charsets.UTF_8)
                    return xml.replace("</w:p>", "\n")
                        .replace(Regex("<[^>]+>"), "")
                        .replace("&amp;", "&").replace("&lt;", "<").replace("&gt;", ">")
                        .replace("&quot;", "\"").replace("&apos;", "'")
                        .trim()
                }
                entry = z.nextEntry
            }
        }
        return ""
    }

    // ---- XLSX ------------------------------------------------------------

    /** One line of text per row. Column B uses a script font so it looks handwritten in Excel. */
    fun xlsxFromLines(lines: List<String>): ByteArray {
        val rows = StringBuilder()
        for ((i, line) in lines.withIndex()) {
            val r = i + 1
            rows.append("<row r=\"$r\"><c r=\"A$r\" t=\"n\"><v>$r</v></c>")
            if (line.isNotBlank()) {
                rows.append("<c r=\"B$r\" t=\"inlineStr\" s=\"1\"><is><t xml:space=\"preserve\">${esc(line)}</t></is></c>")
            }
            rows.append("</row>")
        }
        val ns = "xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\""
        val sheet = XML + "<worksheet $ns><cols>" +
            "<col min=\"1\" max=\"1\" width=\"6\" customWidth=\"1\"/>" +
            "<col min=\"2\" max=\"2\" width=\"90\" customWidth=\"1\"/></cols><sheetData>$rows</sheetData></worksheet>"
        val workbook = XML + "<workbook $ns xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\">" +
            "<sheets><sheet name=\"Answers\" sheetId=\"1\" r:id=\"rId1\"/></sheets></workbook>"
        val styles = XML + "<styleSheet $ns>" +
            "<fonts count=\"2\"><font><sz val=\"11\"/><name val=\"Calibri\"/></font>" +
            "<font><sz val=\"14\"/><color rgb=\"FF1B2A6B\"/><name val=\"Segoe Script\"/></font></fonts>" +
            "<fills count=\"2\"><fill><patternFill patternType=\"none\"/></fill><fill><patternFill patternType=\"gray125\"/></fill></fills>" +
            "<borders count=\"1\"><border><left/><right/><top/><bottom/><diagonal/></border></borders>" +
            "<cellStyleXfs count=\"1\"><xf numFmtId=\"0\" fontId=\"0\" fillId=\"0\" borderId=\"0\"/></cellStyleXfs>" +
            "<cellXfs count=\"2\"><xf numFmtId=\"0\" fontId=\"0\" fillId=\"0\" borderId=\"0\" xfId=\"0\"/>" +
            "<xf numFmtId=\"0\" fontId=\"1\" fillId=\"0\" borderId=\"0\" xfId=\"0\" applyFont=\"1\" applyAlignment=\"1\">" +
            "<alignment wrapText=\"1\" vertical=\"top\"/></xf></cellXfs></styleSheet>"
        val contentTypes = XML +
            "<Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\">" +
            "<Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/>" +
            "<Default Extension=\"xml\" ContentType=\"application/xml\"/>" +
            "<Override PartName=\"/xl/workbook.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml\"/>" +
            "<Override PartName=\"/xl/worksheets/sheet1.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml\"/>" +
            "<Override PartName=\"/xl/styles.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.styles+xml\"/>" +
            "</Types>"
        val rootRels = XML +
            "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">" +
            "<Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument\" Target=\"xl/workbook.xml\"/>" +
            "</Relationships>"
        val wbRels = XML +
            "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">" +
            "<Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet\" Target=\"worksheets/sheet1.xml\"/>" +
            "<Relationship Id=\"rId2\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/styles\" Target=\"styles.xml\"/>" +
            "</Relationships>"
        return zip(
            listOf(
                "[Content_Types].xml" to bytes(contentTypes),
                "_rels/.rels" to bytes(rootRels),
                "xl/workbook.xml" to bytes(workbook),
                "xl/_rels/workbook.xml.rels" to bytes(wbRels),
                "xl/styles.xml" to bytes(styles),
                "xl/worksheets/sheet1.xml" to bytes(sheet)
            )
        )
    }
}
