package org.innovation.mobile.presentation.screens.register

import androidx.lifecycle.ViewModel
import io.github.aakira.napier.Napier
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.innovation.mobile.core.utils.Sanitization

class RegisterViewModel : ViewModel() {

    // Estado del formulario
    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name

    private val _lastName = MutableStateFlow("")
    val lastName: StateFlow<String> = _lastName

    private val _cellPhone = MutableStateFlow("")
    val cellPhone: StateFlow<String> = _cellPhone

    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email

    fun updateName(newName: String) {
        _name.value = Sanitization.sanitizeString(newName)
    }

    fun updateLastName(newLastName: String) {
        _lastName.value = Sanitization.sanitizeString(newLastName)
    }

    fun updateCellPhone(newCellPhone: String) {
        _cellPhone.value = Sanitization.sanitizePhone(newCellPhone)
    }

    fun updateEmail(newEmail: String) {
        _email.value = Sanitization.sanitizeEmail(newEmail)
    }

    // Función para manejar el registro
    fun register() {
        Napier.i("debug se registro al servidor")
    }

    fun RegisterWithOptionFacebook(){
        Napier.i("debug se registro con facebook")
    }

    fun RegisterWithOptionTwitter(){
        Napier.i("debug se registro con Twitter")
    }

    fun RegisterWithOptionGoogle(){
        Napier.i("debug se registro con Google")
    }

}