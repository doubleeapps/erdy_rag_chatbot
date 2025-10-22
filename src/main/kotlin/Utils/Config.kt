package org.mitrais.Utils

import io.github.cdimascio.dotenv.dotenv

object Config {

    val dotenv = dotenv {
        ignoreIfMissing = true
    }
    val appEnv: String = dotenv["APP_ENV"] ?: "production"
    val apiKey: String = dotenv["LMSTUDIO_API_KEY"] ?: "default-api-key"
    val apiUrl: String = dotenv["LMSTUDIO_API_URL"] ?: "default-api-url"
    val modelName: String = dotenv["MODEL_NAME"] ?: "mistral-7b-instruct-v0.2"

}