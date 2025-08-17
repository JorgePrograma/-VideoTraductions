package org.innovation.mobile.core.validation

object ValidationRules {
    val NOT_EMPTY: (String) -> Boolean = { it.isNotBlank() }
    val VALID_EMAIL: (String) -> Boolean = { it.contains("@") && it.contains(".") }
    val VALID_CELL_PHONE: (String) -> Boolean =
        { it.length == 10 && it.startsWith("3") && it.all { char -> char.isDigit() } }
}