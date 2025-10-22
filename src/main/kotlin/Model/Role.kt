package org.mitrais.Models

enum class Role() {
    USER,
    SYSTEM;

    override fun toString(): String = name.lowercase()
}