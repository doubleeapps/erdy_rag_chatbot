package org.mitrais.Interface

interface CollectionInterface {
    suspend fun createCollection(name: String, dim: Int)
    suspend fun hasEmbedding(collectionName: String, hash: String): Boolean
    suspend fun saveEmbeddingHash(collectionName: String, hash: String)
}