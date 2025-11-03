package org.mitrais.Processor


import org.mitrais.Interface.ChatbotInterface
import org.mitrais.Model.ApiResult

class ChatbotProcessor(private val chatbotInterface: ChatbotInterface) {

    suspend fun execute() {
        println("=== Chatbot Menu ===")
        println("1. Use Default Model")
        println("2. Use RAG")
        print("Choose mode (1 or 2): ")

        when (readlnOrNull()) {
            "1" -> startChatLoop(::getResponseFromModel)
            "2" -> startChatLoop(::getResponseUsingRag)
            else -> println("Invalid choice. Exiting.")
        }
    }

    private suspend fun startChatLoop(responseProvider: suspend (String) -> ApiResult<String>) {
        println("\nChatbot started! Type your message ('exit' to quit)\n")

        while (true) {
            print("You: ")
            val input = readlnOrNull() ?: break
            if (input.equals("exit", true)) break

            val response = when (val result = responseProvider(input)) {
                is ApiResult.Success -> result.data
                is ApiResult.Error -> result.message
            }

            println("Bot: $response\n")
        }

        println("Chatbot session ended.")
    }

    private fun getResponseFromModel(input: String): ApiResult<String> =
        chatbotInterface.getResponseFromModel(input)

    private suspend fun getResponseUsingRag(input: String): ApiResult<String> =
        chatbotInterface.getResponseUsingRag(input)

}