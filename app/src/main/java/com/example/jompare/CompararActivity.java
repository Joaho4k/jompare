package com.example.jompare;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import com.google.android.material.button.MaterialButton;

public class CompararActivity extends AppCompatActivity {

    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_comparar);

        int id1 = getIntent().getIntExtra("id1", -1);
        int id2 = getIntent().getIntExtra("id2", -1);

        db = Room.databaseBuilder(
                getApplicationContext(),
                AppDatabase.class,
                "jompare_db"
        ).allowMainThreadQueries().build();

        Celular c1 = db.celularDao().obtenerPorId(id1);
        Celular c2 = db.celularDao().obtenerPorId(id2);

        if (c1 == null || c2 == null) {
            finish();
            return;
        }

        TextView tvTitulo = findViewById(R.id.tvTitulo);

        TextView tvMarca1 = findViewById(R.id.tvMarca1);
        TextView tvMarca2 = findViewById(R.id.tvMarca2);

        TextView tvModelo1 = findViewById(R.id.tvModelo1);
        TextView tvModelo2 = findViewById(R.id.tvModelo2);

        TextView tvProcesador1 = findViewById(R.id.tvProcesador1);
        TextView tvProcesador2 = findViewById(R.id.tvProcesador2);

        TextView tvRam1 = findViewById(R.id.tvRam1);
        TextView tvRam2 = findViewById(R.id.tvRam2);

        TextView tvAlmacenamiento1 = findViewById(R.id.tvAlmacenamiento1);
        TextView tvAlmacenamiento2 = findViewById(R.id.tvAlmacenamiento2);

        ImageView imgCelular1 = findViewById(R.id.imgCelular1);
        ImageView imgCelular2 = findViewById(R.id.imgCelular2);

        TextView tvGanador = findViewById(R.id.tvGanador);

        MaterialButton btnVolver = findViewById(R.id.btnVolver);

        tvTitulo.setText("Comparación");

        tvMarca1.setText(c1.getMarca());
        tvMarca2.setText(c2.getMarca());

        tvModelo1.setText(c1.getModelo());
        tvModelo2.setText(c2.getModelo());

        tvProcesador1.setText(c1.getProcesador());
        tvProcesador2.setText(c2.getProcesador());

        tvRam1.setText(c1.getRam());
        tvRam2.setText(c2.getRam());

        tvAlmacenamiento1.setText(c1.getAlmacenamiento());
        tvAlmacenamiento2.setText(c2.getAlmacenamiento());

        imgCelular1.setImageResource(obtenerImagen(c1.getMarca()));
        imgCelular2.setImageResource(obtenerImagen(c2.getMarca()));

        tvGanador.setText(obtenerGanador(c1, c2));

        resaltarMejor(tvRam1, tvRam2, c1.getRam(), c2.getRam());
        resaltarMejor(
                tvAlmacenamiento1,
                tvAlmacenamiento2,
                c1.getAlmacenamiento(),
                c2.getAlmacenamiento()
        );

        btnVolver.setOnClickListener(v -> finish());
    }

    private void resaltarMejor(TextView tv1, TextView tv2, String valor1, String valor2) {
        int num1 = extraerNumero(valor1);
        int num2 = extraerNumero(valor2);

        if (num1 > num2) {
            tv1.setTextColor(Color.WHITE);
            tv1.setBackgroundColor(Color.parseColor("#16A34A"));

            tv2.setTextColor(Color.BLACK);
            tv2.setBackgroundColor(Color.parseColor("#F3F4F6"));

        } else if (num2 > num1) {
            tv2.setTextColor(Color.WHITE);
            tv2.setBackgroundColor(Color.parseColor("#16A34A"));

            tv1.setTextColor(Color.BLACK);
            tv1.setBackgroundColor(Color.parseColor("#F3F4F6"));

        } else {
            tv1.setTextColor(Color.BLACK);
            tv2.setTextColor(Color.BLACK);

            tv1.setBackgroundColor(Color.parseColor("#DBEAFE"));
            tv2.setBackgroundColor(Color.parseColor("#DBEAFE"));
        }
    }

    private int extraerNumero(String texto) {
        try {
            return Integer.parseInt(texto.replaceAll("[^0-9]", ""));
        } catch (Exception e) {
            return 0;
        }
    }

    private int obtenerImagen(String marca) {
        marca = marca.toLowerCase();

        if (marca.contains("samsung")) {
            return R.drawable.samsung;
        }

        if (marca.contains("apple")) {
            return R.drawable.apple;
        }

        if (marca.contains("google")) {
            return R.drawable.google;
        }

        if (marca.contains("xiaomi")) {
            return R.drawable.xiaomi;
        }

        if (marca.contains("motorola")) {
            return R.drawable.motorola;
        }

        if (marca.contains("oneplus")) {
            return R.drawable.oneplus;
        }

        if (marca.contains("honor")) {
            return R.drawable.honor;
        }

        if (marca.contains("oppo")) {
            return R.drawable.oppo;
        }

        if (marca.contains("realme")) {
            return R.drawable.realme;
        }

        if (marca.contains("vivo")) {
            return R.drawable.vivo;
        }

        if (marca.contains("nothing")) {
            return R.drawable.nothing;
        }

        return R.drawable.default_phone;
    }

    private String obtenerGanador(Celular c1, Celular c2) {
        int puntos1 = 0;
        int puntos2 = 0;

        if (extraerNumero(c1.getRam()) > extraerNumero(c2.getRam())) {
            puntos1++;
        } else if (extraerNumero(c2.getRam()) > extraerNumero(c1.getRam())) {
            puntos2++;
        }

        if (extraerNumero(c1.getAlmacenamiento()) > extraerNumero(c2.getAlmacenamiento())) {
            puntos1++;
        } else if (extraerNumero(c2.getAlmacenamiento()) > extraerNumero(c1.getAlmacenamiento())) {
            puntos2++;
        }

        String p1 = c1.getProcesador().toLowerCase();
        String p2 = c2.getProcesador().toLowerCase();

        if (p1.contains("elite")
                || p1.contains("gen 3")
                || p1.contains("gen 4")
                || p1.contains("a18")) {
            puntos1++;
        }

        if (p2.contains("elite")
                || p2.contains("gen 3")
                || p2.contains("gen 4")
                || p2.contains("a18")) {
            puntos2++;
        }

        if (puntos1 > puntos2) {
            return "🏆 Ganador: " + c1.getMarca() + " " + c1.getModelo();
        }

        if (puntos2 > puntos1) {
            return "🏆 Ganador: " + c2.getMarca() + " " + c2.getModelo();
        }

        return "🤝 Empate: ambos celulares tienen características similares";
    }
}