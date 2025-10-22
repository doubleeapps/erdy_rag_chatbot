package org.mitrais.Models

enum class ErrorMessage(val message: String) {
    CONNECTION_ERROR("Failed to connect to server, make sure connection is active"),
    TIMEOUT("Server timeout"),
    SERVER_ERROR("🔥 Server error."),
    UNKNOWN_ERROR("Unknown error")
}