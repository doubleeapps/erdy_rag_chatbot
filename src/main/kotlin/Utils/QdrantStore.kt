package org.mitrais.Utils

import dev.langchain4j.store.embedding.qdrant.QdrantEmbeddingStore

object QdrantStore {
    val store: QdrantEmbeddingStore by lazy {
        QdrantEmbeddingStore.builder()
            .host("localhost")
            .port(Config.qdrantGRPCPort)
            .collectionName(Config.collectionName)
            .build()
    }
}