package com.example.jompare

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import com.google.android.material.button.MaterialButton
import com.google.android.material.snackbar.Snackbar
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit
import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CelularAdapter
    private lateinit var lista: MutableList<Celular>

    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {

        NotificationHelper.crearCanal(this)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    100
                )
            }
        }

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "jompare_db"
        ).allowMainThreadQueries().build()

        recyclerView = findViewById(R.id.recyclerCelulares)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val btnAgregar = findViewById<MaterialButton>(R.id.btnAgregar)

        btnAgregar.setOnClickListener {
            startActivity(Intent(this, AgregarCelularActivity::class.java))
        }

        cargarCelulares()

        val workRequest = OneTimeWorkRequestBuilder<NotificationWorker>()
            .setInitialDelay(15, TimeUnit.SECONDS)
            .build()

        WorkManager.getInstance(this).enqueue(workRequest)
    }

    override fun onResume() {
        super.onResume()
        cargarCelulares()
    }

    private fun cargarCelulares() {

        lista = db.celularDao().obtenerTodos().toMutableList()

        adapter = CelularAdapter(
            lista,
            object : CelularAdapter.OnItemClickListener {

                override fun onItemClick(celular: Celular) {

                    val intent = Intent(
                        this@MainActivity,
                        AgregarCelularActivity::class.java
                    )

                    intent.putExtra("id", celular.id)

                    startActivity(intent)

                }

                override fun onItemLongClick(celular: Celular) {

                    AlertDialog.Builder(this@MainActivity)
                        .setTitle("Eliminar celular")
                        .setMessage("¿Desea eliminar este celular?")
                        .setPositiveButton("Sí") { _, _ ->

                            db.celularDao().eliminar(celular)

                            Snackbar.make(
                                recyclerView,
                                "Celular eliminado",
                                Snackbar.LENGTH_LONG
                            ).setAction("Deshacer") {

                                db.celularDao().insertar(celular)

                                cargarCelulares()

                            }.show()

                            cargarCelulares()

                        }
                        .setNegativeButton("Cancelar", null)
                        .show()

                }

            }
        )

        recyclerView.adapter = adapter


    }

}