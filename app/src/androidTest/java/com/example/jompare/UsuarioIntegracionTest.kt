package com.example.jompare

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class UsuarioIntegracionTest {

    private lateinit var baseDatos: AppDatabase
    private lateinit var usuarioDao: UsuarioDao

    @Before
    fun prepararBaseDatos() {

        val contexto =
            ApplicationProvider.getApplicationContext<Context>()

        baseDatos = Room.inMemoryDatabaseBuilder(
            contexto,
            AppDatabase::class.java
        )
            .allowMainThreadQueries()
            .build()

        usuarioDao = baseDatos.usuarioDao()
    }

    @After
    fun cerrarBaseDatos() {
        baseDatos.close()
    }

    @Test
    fun insertarUsuario_yLeerlo_retornaDatosCorrectos() {

        // ARRANGE
        val usuario = Usuario(
            "Juan Pérez",
            "juan@correo.com",
            "123456"
        )

        // ACT
        usuarioDao.insertarUsuario(usuario)

        val usuarioRecuperado =
            usuarioDao.buscarCorreo("juan@correo.com")

        // ASSERT
        assertNotNull(
            "El usuario insertado debe encontrarse",
            usuarioRecuperado
        )

        assertEquals(
            "Juan Pérez",
            usuarioRecuperado.nombre
        )

        assertEquals(
            "juan@correo.com",
            usuarioRecuperado.correo
        )

        assertEquals(
            "123456",
            usuarioRecuperado.contraseña
        )
    }

    @Test
    fun login_credencialesCorrectasEIncorrectas_retornaResultadoEsperado() {

        // ARRANGE
        val usuario = Usuario(
            "María López",
            "maria@correo.com",
            "clave123"
        )

        usuarioDao.insertarUsuario(usuario)

        // ACT
        val loginCorrecto =
            usuarioDao.login(
                "maria@correo.com",
                "clave123"
            )

        val loginIncorrecto =
            usuarioDao.login(
                "maria@correo.com",
                "claveIncorrecta"
            )

        // ASSERT
        assertNotNull(
            "Las credenciales correctas deben encontrar al usuario",
            loginCorrecto
        )

        assertEquals(
            "María López",
            loginCorrecto.nombre
        )

        assertEquals(
            "maria@correo.com",
            loginCorrecto.correo
        )

        assertNull(
            "Las credenciales incorrectas deben retornar null",
            loginIncorrecto
        )
    }
}