package org.innovation.mobile.core.validation

fun validateField(
    value: String,
    validationRules: List<(String) -> Boolean>
): Boolean {
    return validationRules.all { it(value) }
}