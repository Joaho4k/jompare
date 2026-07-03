package com.example.jompare;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

public class AgregarCelularActivity extends AppCompatActivity {

    private EditText etMarca, etModelo, etProcesador, etRam, etAlmacenamiento;
    private Button btnGuardar;

    private AppDatabase db;

    private Celular celularEditar = null;
    private int idCelular = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agregar_celular);

        etMarca = findViewById(R.id.etMarca);
        etModelo = findViewById(R.id.etModelo);
        etProcesador = findViewById(R.id.etProcesador);
        etRam = findViewById(R.id.etRam);
        etAlmacenamiento = findViewById(R.id.etAlmacenamiento);

        btnGuardar = findViewById(R.id.btnGuardar);

        db = Room.databaseBuilder(
                getApplicationContext(),
                AppDatabase.class,
                "jompare_db"
        ).allowMainThreadQueries().build();

        // Verificar si viene un ID para editar
        if(getIntent().hasExtra("id")){

            idCelular = getIntent().getIntExtra("id",-1);

            celularEditar = db.celularDao().obtenerPorId(idCelular);

            if(celularEditar!=null){

                etMarca.setText(celularEditar.getMarca());
                etModelo.setText(celularEditar.getModelo());
                etProcesador.setText(celularEditar.getProcesador());
                etRam.setText(celularEditar.getRam());
                etAlmacenamiento.setText(celularEditar.getAlmacenamiento());

                btnGuardar.setText("Actualizar");

            }

        }

        btnGuardar.setOnClickListener(v -> guardarCelular());

    }

    private void guardarCelular(){

        String marca = etMarca.getText().toString().trim();
        String modelo = etModelo.getText().toString().trim();
        String procesador = etProcesador.getText().toString().trim();
        String ram = etRam.getText().toString().trim();
        String almacenamiento = etAlmacenamiento.getText().toString().trim();

        if(marca.isEmpty() || modelo.isEmpty() ||
                procesador.isEmpty() ||
                ram.isEmpty() ||
                almacenamiento.isEmpty()){

            Toast.makeText(this,
                    "Complete todos los campos",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        // EDITAR
        if(celularEditar!=null){

            celularEditar.setMarca(marca);
            celularEditar.setModelo(modelo);
            celularEditar.setProcesador(procesador);
            celularEditar.setRam(ram);
            celularEditar.setAlmacenamiento(almacenamiento);

            db.celularDao().actualizar(celularEditar);

            Toast.makeText(this,
                    "Celular actualizado",
                    Toast.LENGTH_SHORT).show();

        }else{

            // CREAR

            Celular celular = new Celular(
                    marca,
                    modelo,
                    procesador,
                    ram,
                    almacenamiento
            );

            db.celularDao().insertar(celular);

            Toast.makeText(this,
                    "Celular agregado",
                    Toast.LENGTH_SHORT).show();

        }

        finish();

    }

}