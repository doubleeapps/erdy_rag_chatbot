package org.mitrais.Utils

import io.github.cdimascio.dotenv.dotenv

object Config {

    val dotenv = dotenv {
        ignoreIfMissing = true
    }
    val appEnv: String = dotenv["APP_ENV"] ?: "production"
    val apiKey: String = dotenv["LMSTUDIO_API_KEY"] ?: "default-api-key"
    val apiUrl: String = dotenv["LMSTUDIO_API_URL"] ?: "default-api-url"
    val modelName: String = dotenv["MODEL_NAME"] ?: "mistral-7b-instruct-v0.2"
    val embeddingModel: String = dotenv["EMBEDDING_MODEL"] ?: "qwen3-embedding-0.6b"
    val fileLocation: String = dotenv["FILE_LOCATION"] ?: ""
    val chunkSize: Int = dotenv["CHUNK_SIZE"]?.toIntOrNull() ?: 500
    val chunkOverlap: Int = dotenv["CHUNK_OVERLAP"]?.toIntOrNull() ?: 100
    val embeddingURL: String = dotenv["EMBEDDING_URL"] ?: "http://localhost:1234/v1/embeddings"
    val collectionName: String = dotenv["COLLECTION_NAME"] ?: "docs_collection"
    val baseURL: String = dotenv["BASE_URL"] ?: "http://localhost:1234/v1"
    val qdrantHttpPort: Int = dotenv["QDRANT_HTTP_PORT"]?.toIntOrNull() ?: 6333
    val qdrantGRPCPort: Int = dotenv["QDRANT_GRPC_PORT"]?.toIntOrNull() ?: 6334
    val vectorDim: Int = dotenv["VECTOR_DIM"]?.toIntOrNull() ?: 1536


}