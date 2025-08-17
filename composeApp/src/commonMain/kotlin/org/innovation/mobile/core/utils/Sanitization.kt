package org.innovation.mobile.core.utils

object Sanitization {

    // Sanitiza una cadena de texto, permitiendo un solo espacio entre palabras
    fun sanitizeString(name: String): String {
        // Paso 1: Eliminar espacios al inicio y al final
        val trimmedName = name.trim()

        // Paso 2: Reemplazar múltiples espacios por un solo espacio
        val singleSpacedName = trimmedName.replace(Regex("\\s+"), " ")

        // Paso 3: Eliminar caracteres no deseados (excepto letras y espacios)
        val sanitizedName = singleSpacedName.replace(Regex("[^a-zA-Z ]"), "")

        return sanitizedName
    }

    // Sanitiza un número de teléfono
    fun sanitizePhone(phone: String): String {
        // Paso 1: Eliminar todos los caracteres que no sean números
        val digitsOnly = phone.replace(Regex("[^0-9]"), "")

        // Paso 2: Validar que el primer carácter sea "3" y que tenga exactamente 10 dígitos
        return if (digitsOnly.startsWith("3") && digitsOnly.length == 10) {
            digitsOnly
        } else {
            "" // Retorna una cadena vacía si no cumple con las validaciones
        }
    }
    // Sanitiza un correo electrónico
    fun sanitizeEmail(email: String): String {
        // Paso 1: Eliminar espacios al inicio y al final y convertir a minúsculas
        val trimmedEmail = email.trim().lowercase()

        // Paso 2: Validar el formato básico del correo electrónico
        return if (isValidEmail(trimmedEmail)) {
            trimmedEmail
        } else {
            "" // Retorna una cadena vacía si el correo no es válido
        }
    }

    // Función auxiliar para validar el formato de un correo electrónico
    private fun isValidEmail(email: String): Boolean {
        val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\$")
        return emailRegex.matches(email)
    }
}