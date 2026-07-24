package com.example.jompare

object Validaciones {

    fun validarCorreo(correo: String): Boolean {
        val expresionCorreo =
            Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

        return correo.matches(expresionCorreo)
    }

    fun validarContrasena(contrasena: String): Boolean {
        return contrasena.length in 6..20
    }

    fun validarConfirmacion(
        contrasena: String,
        confirmacion: String
    ): Boolean {
        return contrasena.isNotEmpty() &&
                contrasena == confirmacion
    }
}