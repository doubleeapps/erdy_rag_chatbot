package org.mitrais.Service

import dev.langchain4j.data.document.Metadata
import dev.langchain4j.data.embedding.Embedding
import dev.langchain4j.data.segment.TextSegment
import dev.langchain4j.store.embedding.qdrant.QdrantEmbeddingStore
import org.mitrais.Interface.EmbeddingInterface
import org.mitrais.Model.EmbeddingModel
import org.mitrais.Utils.Config

class EmbeddingService : EmbeddingInterface {
    override fun embedAll(
        qdrantEmbeddingStore: QdrantEmbeddingStore,
        embeddingModel: EmbeddingModel,
        textSegments: List<TextSegment>,
        pdfHash: String) {

        val response = embeddingModel.embedAll(textSegments)
        val embeddings: List<Embedding> = response.content()

        val textSegmentsWithPayload = textSegments.map { segment ->
            val metadata = Metadata()
            metadata.put("pdf_hash", pdfHash)
            TextSegment.from(segment.text(), metadata)
        }

        qdrantEmbeddingStore.addAll(embeddings, textSegmentsWithPayload)
        println("✅ ${textSegments.size} Success save to Qdrant!")
    }

    override fun initializeModel(): EmbeddingModel {
        val model = EmbeddingModel(
            apiUrl = Config.embeddingURL,
            modelName = Config.embeddingModel
        )
        return model
    }

}