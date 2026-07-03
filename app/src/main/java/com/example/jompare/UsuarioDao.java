package com.example.jompare;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

@Dao
public interface UsuarioDao {

    @Insert
    void insertarUsuario(Usuario usuario);

    @Query("SELECT * FROM usuarios WHERE correo=:correo AND contraseña=:password LIMIT 1")
    Usuario login(String correo, String password);

    @Query("SELECT * FROM usuarios WHERE correo=:correo LIMIT 1")
    Usuario buscarCorreo(String correo);
}