package com.soaint.appmenu.core

enum class TpRol(val description: String) {
    SUPERVISOR("Supervisor"),
    OPERADOR("Operador");

    companion object {
        fun findFromDescription(description: String): TpRol? {
            return entries.find { it.description.equals(description, ignoreCase = true) }
        }
    }
}