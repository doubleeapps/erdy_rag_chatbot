package org.mitrais.Interface

import dev.langchain4j.data.segment.TextSegment
import dev.langchain4j.store.embedding.qdrant.QdrantEmbeddingStore
import org.mitrais.Model.EmbeddingModel

interface EmbeddingInterface {
    fun embedAll(
        qdrantEmbeddingStore: QdrantEmbeddingStore,
        embeddingModel: EmbeddingModel, texts: List<TextSegment>, pdfHash: String)

    fun initializeModel(): EmbeddingModel
}