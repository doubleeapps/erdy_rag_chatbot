package org.mitrais.Interface

import org.mitrais.Model.ApiResult

interface ChatbotService {
    fun getResponseModel(message: String): ApiResult<String>
}