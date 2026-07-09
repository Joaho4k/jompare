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
import androidx.appcompat.widget.SearchView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

    private lateinit var adapter: CelularAdapter
    private lateinit var lista: MutableList<Celular>

    private lateinit var db: AppDatabase
    private var primerCelular: Celular? = null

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

        if (db.celularDao().obtenerTodos().isEmpty()) {

            db.celularDao().insertar(Celular("Samsung", "Galaxy S25", "Snapdragon 8 Elite", "12 GB", "256 GB"))
            db.celularDao().insertar(Celular("Samsung", "Galaxy S25+", "Snapdragon 8 Elite", "12 GB", "512 GB"))
            db.celularDao().insertar(Celular("Samsung", "Galaxy S24 FE", "Exynos 2400e", "8 GB", "256 GB"))
            db.celularDao().insertar(Celular("Samsung", "Galaxy S23", "Snapdragon 8 Gen 2", "8 GB", "256 GB"))

            db.celularDao().insertar(Celular("Apple", "iPhone 16", "Apple A18", "8 GB", "256 GB"))
            db.celularDao().insertar(Celular("Apple", "iPhone 16 Pro", "Apple A18 Pro", "8 GB", "256 GB"))
            db.celularDao().insertar(Celular("Apple", "iPhone 15", "Apple A16 Bionic", "6 GB", "128 GB"))
            db.celularDao().insertar(Celular("Apple", "iPhone 15 Pro", "Apple A17 Pro", "8 GB", "256 GB"))

            db.celularDao().insertar(Celular("Google", "Pixel 9", "Tensor G4", "12 GB", "256 GB"))
            db.celularDao().insertar(Celular("Google", "Pixel 9 Pro", "Tensor G4", "16 GB", "256 GB"))
            db.celularDao().insertar(Celular("Google", "Pixel 9a", "Tensor G4", "8 GB", "128 GB"))
            db.celularDao().insertar(Celular("Google", "Pixel 8 Pro", "Tensor G3", "12 GB", "256 GB"))

            db.celularDao().insertar(Celular("Motorola", "Edge 60 Fusion", "Dimensity 7400", "12 GB", "256 GB"))
            db.celularDao().insertar(Celular("Motorola", "Moto G86", "Dimensity 7300", "8 GB", "256 GB"))

            db.celularDao().insertar(Celular("Xiaomi", "15T", "Dimensity 8400", "12 GB", "256 GB"))
            db.celularDao().insertar(Celular("Xiaomi", "15T Pro", "Dimensity 9400+", "12 GB", "512 GB"))
            db.celularDao().insertar(Celular("Xiaomi", "Poco X7 Pro", "Dimensity 8400 Ultra", "12 GB", "256 GB"))
            db.celularDao().insertar(Celular("Xiaomi", "Redmi Note 15 Pro", "Snapdragon 7s Gen 3", "8 GB", "256 GB"))

            db.celularDao().insertar(Celular("OnePlus", "13", "Snapdragon 8 Elite", "16 GB", "512 GB"))
            db.celularDao().insertar(Celular("OnePlus", "13R", "Snapdragon 8 Gen 3", "12 GB", "256 GB"))

            db.celularDao().insertar(Celular("Nothing", "Phone (3a)", "Snapdragon 7s Gen 3", "12 GB", "256 GB"))

            db.celularDao().insertar(Celular("Honor", "Magic7 Pro", "Snapdragon 8 Elite", "12 GB", "512 GB"))

            db.celularDao().insertar(Celular("Oppo", "Find X8", "Dimensity 9400", "16 GB", "512 GB"))

            db.celularDao().insertar(Celular("Realme", "GT 7", "Dimensity 9400e", "12 GB", "512 GB"))

            db.celularDao().insertar(Celular("Vivo", "X200 Pro", "Dimensity 9400", "16 GB", "512 GB"))
        }

        recyclerView = findViewById(R.id.recyclerCelulares)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val btnAgregar = findViewById<MaterialButton>(R.id.btnAgregar)
        val searchView = findViewById<SearchView>(R.id.searchView)


        btnAgregar.setOnClickListener {
            startActivity(Intent(this, AgregarCelularActivity::class.java))
        }

        cargarCelulares()

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {

            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {

                adapter.filtrar(newText ?: "")

                return true
            }
        })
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

                    val opciones = arrayOf("Editar", "Comparar", "Cancelar")

                    AlertDialog.Builder(this@MainActivity)
                        .setTitle("${celular.marca} ${celular.modelo}")
                        .setItems(opciones) { dialog, which ->

                            when (which) {

                                0 -> {
                                    val intent = Intent(
                                        this@MainActivity,
                                        AgregarCelularActivity::class.java
                                    )

                                    intent.putExtra("id", celular.id)

                                    startActivity(intent)
                                }

                                1 -> {
                                    if (primerCelular == null) {

                                        primerCelular = celular

                                        Snackbar.make(
                                            recyclerView,
                                            "Primer celular seleccionado: ${celular.marca} ${celular.modelo}",
                                            Snackbar.LENGTH_SHORT
                                        ).show()

                                    } else {

                                        val intent = Intent(
                                            this@MainActivity,
                                            CompararActivity::class.java
                                        )

                                        intent.putExtra("id1", primerCelular!!.id)
                                        intent.putExtra("id2", celular.id)

                                        primerCelular = null

                                        startActivity(intent)
                                    }
                                }

                                2 -> {
                                    dialog.dismiss()
                                }
                            }
                        }
                        .show()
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