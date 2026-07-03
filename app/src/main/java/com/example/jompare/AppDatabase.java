package com.example.jompare;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(
        entities = {
                Usuario.class,
                Celular.class
        },
        version = 2
)
public abstract class AppDatabase extends RoomDatabase {

    public abstract UsuarioDao usuarioDao();

    public abstract CelularDao celularDao();

}