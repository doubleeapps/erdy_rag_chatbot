package org.mitrais.Interface

import org.mitrais.Model.ApiResult

interface ApiRequestModel {
    fun callModel(message: String): ApiResult<String>
}