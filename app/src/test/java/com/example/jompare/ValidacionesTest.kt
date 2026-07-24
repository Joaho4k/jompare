package com.example.jompare

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidacionesTest {

    @Test
    fun validarCorreo_casosValidosInvalidosYDeBorde() {

        // ARRANGE
        val correoValido = "usuario@universidad.edu.ec"
        val correoInvalido = "usuariosindominio.com"
        val correoConDosArrobas = "usuario@@correo.com"

        // ACT
        val resultadoValido =
            Validaciones.validarCorreo(correoValido)

        val resultadoInvalido =
            Validaciones.validarCorreo(correoInvalido)

        val resultadoCasoBorde =
            Validaciones.validarCorreo(correoConDosArrobas)

        // ASSERT
        assertTrue(
            "El correo con formato correcto debe ser válido",
            resultadoValido
        )

        assertFalse(
            "El correo sin @ debe ser inválido",
            resultadoInvalido
        )

        assertFalse(
            "El correo con dos @ debe ser inválido",
            resultadoCasoBorde
        )
    }

    @Test
    fun validarContrasena_casosValidosInvalidosYDeBorde() {

        // ARRANGE
        val contrasenaValida = "Clave123"
        val contrasenaInvalida = "12345"
        val contrasenaLimiteMinimo = "abc123"

        // ACT
        val resultadoValido =
            Validaciones.validarContrasena(contrasenaValida)

        val resultadoInvalido =
            Validaciones.validarContrasena(contrasenaInvalida)

        val resultadoCasoBorde =
            Validaciones.validarContrasena(contrasenaLimiteMinimo)

        // ASSERT
        assertTrue(
            "Una contraseña entre 6 y 20 caracteres debe ser válida",
            resultadoValido
        )

        assertFalse(
            "Una contraseña menor de 6 caracteres debe ser inválida",
            resultadoInvalido
        )

        assertTrue(
            "Una contraseña de exactamente 6 caracteres debe ser válida",
            resultadoCasoBorde
        )
    }

    @Test
    fun validarConfirmacion_casosValidosInvalidosYDeBorde() {

        // ARRANGE
        val contrasena = "Clave123"
        val confirmacionCorrecta = "Clave123"
        val confirmacionIncorrecta = "Clave456"
        val confirmacionConMinusculas = "clave123"

        // ACT
        val resultadoCorrecto =
            Validaciones.validarConfirmacion(
                contrasena,
                confirmacionCorrecta
            )

        val resultadoIncorrecto =
            Validaciones.validarConfirmacion(
                contrasena,
                confirmacionIncorrecta
            )

        val resultadoCasoBorde =
            Validaciones.validarConfirmacion(
                contrasena,
                confirmacionConMinusculas
            )

        // ASSERT
        assertTrue(
            "Las contraseñas iguales deben coincidir",
            resultadoCorrecto
        )

        assertFalse(
            "Las contraseñas diferentes no deben coincidir",
            resultadoIncorrecto
        )

        assertFalse(
            "La validación debe distinguir mayúsculas y minúsculas",
            resultadoCasoBorde
        )
    }
}