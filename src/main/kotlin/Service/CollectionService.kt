package org.mitrais.Service

import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import org.mitrais.Interface.CollectionInterface
import org.mitrais.Utils.Config

@Serializable
data class QdrantResponse(
    val status: String,
    val result: JsonElement? = null,
    val time: Double? = null
)

class CollectionService(
    private val host: String = "localhost",
    private val restPort: Int = Config.qdrantHttpPort,
) : CollectionInterface {
    private val httpClient = HttpClient(CIO)
    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun createCollection(name: String, dim: Int) {
        if (collectionExists(name)) {
            return
        }
        val url = "http://$host:$restPort/collections/$name"
        val body = """
            {
              "vectors": {
                "size": $dim,
                "distance": "Cosine"
              }
            }
        """.trimIndent()

        try {
            val response: HttpResponse = httpClient.put(url) {
                contentType(ContentType.Application.Json)
                setBody(body)
            }

            val result = json.decodeFromString<QdrantResponse>(response.bodyAsText())

            if (result.status == "ok") {
                println("Collection '$name' created.")
            } else {
                println("Failed to create collection '$name': ${result.result}")
            }

        } catch (e: Exception) {
            println("Error on collection '$name': ${e.message}")
        }
    }

    override suspend fun hasEmbedding(collectionName: String, hash: String): Boolean {
        val body = """
        {
          "filter": {
            "must": [
              { "key": "pdf_hash", "match": { "value": "$hash" } }
            ]
          },
          "limit": 1
        }
    """.trimIndent()

        val response = httpClient.post("http://$host:$restPort/collections/$collectionName/points/scroll") {
            setBody(body)
            contentType(ContentType.Application.Json)
        }

        val responseBody = response.bodyAsText()


        // Check if any point returned
        return responseBody.contains("\"points\":[") &&
                !responseBody.contains("\"points\":[]")
    }


    override suspend fun saveEmbeddingHash(collectionName: String, hash: String) {
        val body = """
        {
            "points": [
                {
                    "id": "${System.currentTimeMillis()}",
                    "vector": [0.0],
                    "payload": { "pdf_hash": "$hash" }
                }
            ]
        }
    """.trimIndent()

        httpClient.put("http://$host:$restPort/collections/$collectionName/points") {
            setBody(body)
            contentType(ContentType.Application.Json)
        }
    }

    suspend fun collectionExists(name: String): Boolean {
        val url = "http://$host:$restPort/collections/$name"

        return try {
            val response: HttpResponse = httpClient.get(url)
            response.status == HttpStatusCode.OK
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}