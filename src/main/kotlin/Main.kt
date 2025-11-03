package org.mitrais


import kotlinx.coroutines.runBlocking
import org.mitrais.Processor.ChatbotProcessor
import org.mitrais.Repository.ModelRepository
import org.mitrais.Service.*


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() = runBlocking {


    val repository = ModelRepository()
    val pdfBoxLoader = PdfManagementService()
    val embedding = EmbeddingService()
    val langChain = LangChainService()
    val collection = CollectionService()

    val chatbotService = ChatbotService(
        repository,
        pdfBoxLoader,
        embedding,
        langChain,
        collection
    )
    val processor = ChatbotProcessor(chatbotService)

    val result = processor.execute()
    println(result)

}