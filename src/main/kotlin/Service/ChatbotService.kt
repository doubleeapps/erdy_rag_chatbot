package org.mitrais.Service

import org.mitrais.Interface.*
import org.mitrais.Model.ApiResult
import org.mitrais.Models.ChatMessage
import org.mitrais.Models.Role
import org.mitrais.Repository.ModelRepository
import org.mitrais.Utils.Config
import org.mitrais.Utils.HashUtils
import org.mitrais.Utils.QdrantStore

class ChatbotService(
    private val repository: ModelRepository,
    private val pdfBoxLoaderInterface: PdfBoxLoaderInterface,
    private val embeddingInterface: EmbeddingInterface,
    private val langChainInterface: LangChainInterface,
    private val collectionInterface: CollectionInterface
) :
    ChatbotInterface {

    override fun getResponseFromModel(message: String): ApiResult<String> {
        return repository.callModel(ChatMessage.constructChatRequest(Role.USER.toString(), message))
    }

    override suspend fun getResponseUsingRag(message: String): ApiResult<String> {
        collectionInterface.createCollection(Config.collectionName, Config.vectorDim)
        val qdrantStore = QdrantStore.store
        val embeddingModel = embeddingInterface.initializeModel()

        return try {
            val pdfTexts = pdfBoxLoaderInterface.load(Config.fileLocation)

            if (pdfTexts.isEmpty()) {
                return ApiResult.Error("PDF file is empty or could not be loaded.")
            }

            val pdfHash = HashUtils.hashText(pdfTexts)
            val alreadyEmbedded = collectionInterface.hasEmbedding(Config.collectionName, pdfHash)
            if (!alreadyEmbedded) {
                val textsSegment = pdfBoxLoaderInterface.processPDF(pdfTexts)
                val qdrantStore = QdrantStore.store
                val embeddingModel = embeddingInterface.initializeModel()

                embeddingInterface.embedAll(qdrantStore, embeddingModel, textsSegment, pdfHash)

                collectionInterface.saveEmbeddingHash(Config.collectionName, pdfHash)
            }

            val ragChain = langChainInterface.initializeLangChain(qdrantStore, embeddingModel)

            println("\nQuestion: $message")
            val answer = ragChain.execute(message)

            ApiResult.Success(answer)
        } catch (e: Exception) {
            e.printStackTrace()
            ApiResult.Error("Error during RAG process: ${e.message}")
        }
    }
}