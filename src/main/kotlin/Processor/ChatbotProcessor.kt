package org.mitrais.Processor

import org.mitrais.Interface.ChatbotService
import org.mitrais.Model.ApiResult

class ChatbotProcessor(private val chatbotService: ChatbotService) {

    fun processChatRequestUsingCLI(message: String): String {
        val result: ApiResult<String> = chatbotService.getResponseModel(message)

        return when (result) {
            is ApiResult.Success -> result.data
            is ApiResult.Error -> result.message
        }
    }
}