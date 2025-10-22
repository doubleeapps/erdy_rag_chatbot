package org.mitrais.Repository

import com.google.gson.Gson
import com.google.gson.JsonObject
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.mitrais.Interface.ApiRequestModel
import org.mitrais.Model.ApiResult
import org.mitrais.Utils.Config
import org.mitrais.Utils.ErrorMapper
import org.mitrais.Utils.NetworkConfig

class ModelRepository : ApiRequestModel {
    val client = NetworkConfig.httpClient
    val gson = Gson()
    override fun callModel(message: String): ApiResult<String> {
        return try {
            val request = Request.Builder()
                .url(Config.apiUrl)
                .post(message.toRequestBody("application/json".toMediaType()))
                .build()
            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    return ApiResult.Error("HTTP Error: ${response.code}")
                }

                val jsonResponse = gson.fromJson(response.body?.string(), JsonObject::class.java)
                val reply = jsonResponse["choices"]
                    .asJsonArray[0]
                    .asJsonObject["message"]
                    .asJsonObject["content"]
                    .asString
                    .trim()

                ApiResult.Success(reply)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            val message = ErrorMapper(e).mapToErrorMessage(e)
            return ApiResult.Error(message)
        }
    }
}