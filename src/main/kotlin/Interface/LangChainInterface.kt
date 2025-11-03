package org.mitrais.Interface

import dev.langchain4j.chain.ConversationalRetrievalChain
import dev.langchain4j.store.embedding.qdrant.QdrantEmbeddingStore
import org.mitrais.Model.EmbeddingModel

interface LangChainInterface {
    fun initializeLangChain( qdrantEmbeddingStore: QdrantEmbeddingStore,
                             embeddingModel: EmbeddingModel) : ConversationalRetrievalChain
}