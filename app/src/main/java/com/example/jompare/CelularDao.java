package com.example.jompare;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface CelularDao {

    @Insert
    void insertar(Celular celular);

    @Query("SELECT * FROM celulares")
    List<Celular> obtenerTodos();

    @Query("SELECT * FROM celulares WHERE id=:id")
    Celular obtenerPorId(int id);

    @Update
    void actualizar(Celular celular);

    @Delete
    void eliminar(Celular celular);

}