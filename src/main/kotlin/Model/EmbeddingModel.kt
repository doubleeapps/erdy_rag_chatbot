package org.mitrais.Model

import dev.langchain4j.data.embedding.Embedding
import dev.langchain4j.data.segment.TextSegment
import dev.langchain4j.model.embedding.EmbeddingModel
import dev.langchain4j.model.output.Response
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.net.HttpURLConnection
import java.net.URL

class EmbeddingModel(
    private val apiUrl: String,
    private val modelName: String
) : EmbeddingModel {
    @Serializable
    data class EmbeddingRequest(val model: String, val input: String)

    @Serializable
    data class EmbeddingResponse(val data: List<EmbeddingData>) {
        @Serializable
        data class EmbeddingData(val embedding: List<Float>)
    }

    private val json = Json { ignoreUnknownKeys = true }

    override fun embedAll(texts: List<TextSegment>): Response<List<Embedding>> {
        val embeddings = texts.mapNotNull { text ->
            val reqBody = json.encodeToString(
                EmbeddingRequest.serializer(),
                EmbeddingRequest(modelName, text.text())
            )
            try {
                val conn = URL(apiUrl).openConnection() as HttpURLConnection
                conn.requestMethod = "POST"
                conn.setRequestProperty("Content-Type", "application/json")
                conn.doOutput = true
                conn.outputStream.use { it.write(reqBody.toByteArray()) }

                val responseText = conn.inputStream.bufferedReader().readText()
                val parsed = json.decodeFromString(EmbeddingResponse.serializer(), responseText)
                val vector = parsed.data.firstOrNull()?.embedding ?: return@mapNotNull null
                Embedding(vector.toFloatArray())
            } catch (e: Exception) {
                println("Failed to embedding: ${e.message}")
                null
            }
        }
        return Response.from(embeddings)
    }
}