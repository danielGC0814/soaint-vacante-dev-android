package com.soaint.appmenu.network.model

data class ResponseGlobal<T>(
    val codigo: Int,
    val data: T)