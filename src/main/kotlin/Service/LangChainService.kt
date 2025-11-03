package org.mitrais.Service

import dev.langchain4j.chain.ConversationalRetrievalChain
import dev.langchain4j.memory.ChatMemory
import dev.langchain4j.memory.chat.MessageWindowChatMemory
import dev.langchain4j.model.chat.ChatLanguageModel
import dev.langchain4j.model.openai.OpenAiChatModel
import dev.langchain4j.rag.content.retriever.ContentRetriever
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever
import dev.langchain4j.store.embedding.qdrant.QdrantEmbeddingStore
import org.mitrais.Interface.LangChainInterface
import org.mitrais.Model.EmbeddingModel
import org.mitrais.Utils.Config

class LangChainService : LangChainInterface {
    override fun initializeLangChain(
        qdrantEmbeddingStore: QdrantEmbeddingStore,
        embeddingModel: EmbeddingModel,
    ): ConversationalRetrievalChain {

        val llm: ChatLanguageModel = OpenAiChatModel.builder()
            .baseUrl(Config.baseURL)
            .apiKey(Config.apiKey)
            .modelName(Config.modelName)
            .temperature(0.3)
            .maxRetries(1)
            .build()

        val contentRetriever: ContentRetriever = EmbeddingStoreContentRetriever.builder()
            .embeddingStore(qdrantEmbeddingStore)
            .embeddingModel(embeddingModel)
            .maxResults(2)
            .minScore(0.5)
            .build()

        val chatMemory: ChatMemory = MessageWindowChatMemory.withMaxMessages(10)

        val ragChain = ConversationalRetrievalChain.builder()
            .chatLanguageModel(llm)
            .contentRetriever(contentRetriever)
            .chatMemory(chatMemory)
            .build()

        return ragChain
    }
}