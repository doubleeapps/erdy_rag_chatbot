package org.mitrais.Service

import org.mitrais.Interface.ChatbotService
import org.mitrais.Model.ApiResult
import org.mitrais.Models.ChatMessage
import org.mitrais.Models.Role
import org.mitrais.Repository.ModelRepository

class ModelService(private val repository: ModelRepository) : ChatbotService {

    override fun getResponseModel(message: String): ApiResult<String> {

        return repository.callModel(ChatMessage.constructChatRequest(Role.USER.toString(), message))
    }
}