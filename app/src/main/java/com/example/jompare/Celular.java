package com.example.jompare;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "celulares")
public class Celular {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String marca;
    private String modelo;
    private String procesador;
    private String ram;
    private String almacenamiento;

    public Celular(String marca,
                   String modelo,
                   String procesador,
                   String ram,
                   String almacenamiento) {

        this.marca = marca;
        this.modelo = modelo;
        this.procesador = procesador;
        this.ram = ram;
        this.almacenamiento = almacenamiento;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id=id;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getProcesador() {
        return procesador;
    }

    public String getRam() {
        return ram;
    }

    public String getAlmacenamiento() {
        return almacenamiento;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setProcesador(String procesador) {
        this.procesador = procesador;
    }

    public void setRam(String ram) {
        this.ram = ram;
    }

    public void setAlmacenamiento(String almacenamiento) {
        this.almacenamiento = almacenamiento;
    }
}