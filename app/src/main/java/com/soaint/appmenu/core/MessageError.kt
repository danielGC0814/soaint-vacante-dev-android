package com.soaint.appmenu.core

enum class MessageError(val description: String) {
    NOT_DATA("No se encontraron datos"),
    ERROR("Error en el servidor"),
    UNKNOWN("Error desconocido"),
    FAIL_NETWORK("Sin conexión a Internet"),
    ERROR_NETWORK("Error de red"),
    TIMEOUT("Tiempo de espera agotado")
}