package org.mitrais.Models

import com.google.gson.Gson
import org.mitrais.Utils.Config

data class ChatMessage(
    val messages: String,
    val role: String

) {
    companion object {
        fun constructChatRequest(role: String, messages: String): String {
            return Gson().toJson(
                mapOf(
                    "model" to Config.modelName,
                    "messages" to listOf(
                        mapOf("role" to role, "content" to messages)
                    )
                )
            )
        }
    }
}
