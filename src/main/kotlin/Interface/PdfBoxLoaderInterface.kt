package org.mitrais.Interface

import dev.langchain4j.data.segment.TextSegment

interface PdfBoxLoaderInterface {
    fun load(filePath: String): String
    fun processPDF(text: String): List<TextSegment>
}