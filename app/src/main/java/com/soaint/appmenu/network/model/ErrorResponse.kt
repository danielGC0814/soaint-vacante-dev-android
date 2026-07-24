package com.soaint.appmenu.network.model

import com.google.gson.annotations.SerializedName

data class ErrorResponse (
    @SerializedName("codigo")
    val code: Int,
    @SerializedName("mensaje")
    val message: String)