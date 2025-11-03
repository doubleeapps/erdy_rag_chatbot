package org.mitrais.Service

import dev.langchain4j.data.document.Document
import dev.langchain4j.data.document.splitter.DocumentSplitters
import dev.langchain4j.data.segment.TextSegment
import io.netty.util.internal.StringUtil
import org.apache.pdfbox.pdmodel.PDDocument
import org.apache.pdfbox.text.PDFTextStripper
import org.mitrais.Interface.PdfBoxLoaderInterface
import org.mitrais.Utils.Config

class PdfManagementService : PdfBoxLoaderInterface {
    override fun load(filePath: String): String {
        val inputStream = javaClass.classLoader.getResourceAsStream(filePath)
            ?: throw IllegalArgumentException("File not found in the resources: $filePath")

        return try {
            PDDocument.load(inputStream).use { doc ->
                PDFTextStripper().getText(doc)
            }
        } catch (e: Exception) {
            println("⚠️ Failed to load as PDF: ${e.message}")
            StringUtil.EMPTY_STRING
        }
    }

    override fun processPDF(texts: String): List<TextSegment> {
        val document = Document.from(texts)
        val splitter = DocumentSplitters.recursive(Config.chunkSize, Config.chunkOverlap) // chunk_size=500, overlap=100
        val segments: List<TextSegment> = splitter.split(document)

        println("✅ Total segments: ${segments.size}")
        return segments
    }
}