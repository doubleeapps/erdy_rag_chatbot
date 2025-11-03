package org.mitrais.Interface

import org.mitrais.Model.ApiResult

interface ChatbotInterface {
    fun getResponseFromModel(message: String): ApiResult<String>
    suspend fun getResponseUsingRag(message: String): ApiResult<String>
}