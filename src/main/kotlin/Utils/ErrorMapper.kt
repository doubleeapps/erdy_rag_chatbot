package org.mitrais.Utils

import org.mitrais.Models.ErrorMessage

class ErrorMapper (e: Exception){
    fun mapToErrorMessage(e: Exception): String {
        return when (e) {
            is java.net.SocketTimeoutException -> ErrorMessage.TIMEOUT.message
            is java.net.SocketException -> ErrorMessage.CONNECTION_ERROR.message
            is java.io.IOException -> ErrorMessage.SERVER_ERROR.message
            else -> ErrorMessage.UNKNOWN_ERROR.message
        }
    }
}