package com.example.jompare;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class RegisterActivity extends AppCompatActivity {

    private TextInputLayout tilName, tilEmail, tilPassword;
    private TextInputEditText etName, etEmail, etPassword;
    private MaterialButton btnRegister;

    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        tilName = findViewById(R.id.tilRegName);
        tilEmail = findViewById(R.id.tilRegEmail);
        tilPassword = findViewById(R.id.tilRegPassword);

        etName = findViewById(R.id.etRegName);
        etEmail = findViewById(R.id.etRegEmail);
        etPassword = findViewById(R.id.etRegPassword);

        btnRegister = findViewById(R.id.btnRegisterSubmit);

        TextView tvLogin = findViewById(R.id.tvBackToLogin);

        db = Room.databaseBuilder(
                getApplicationContext(),
                AppDatabase.class,
                "jompare_db"
        ).allowMainThreadQueries().build();

        btnRegister.setOnClickListener(v -> registrarUsuario());

        tvLogin.setOnClickListener(v -> {
            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
            finish();
        });
    }

    private void registrarUsuario() {

        tilName.setError(null);
        tilEmail.setError(null);
        tilPassword.setError(null);

        String nombre = etName.getText().toString().trim();
        String correo = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if(nombre.isEmpty()){
            tilName.setError("Ingrese su nombre");
            return;
        }

        if(correo.isEmpty()){
            tilEmail.setError("Ingrese un correo");
            return;
        }

        if(!Patterns.EMAIL_ADDRESS.matcher(correo).matches()){
            tilEmail.setError("Correo inválido");
            return;
        }

        if(password.isEmpty()){
            tilPassword.setError("Ingrese una contraseña");
            return;
        }

        if(password.length() < 6){
            tilPassword.setError("Mínimo 6 caracteres");
            return;
        }

        Usuario existe = db.usuarioDao().buscarCorreo(correo);

        if(existe != null){
            tilEmail.setError("Ese correo ya está registrado");
            return;
        }

        Usuario usuario = new Usuario(nombre, correo, password);

        db.usuarioDao().insertarUsuario(usuario);

        Toast.makeText(this,
                "Usuario registrado correctamente",
                Toast.LENGTH_LONG).show();

        startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
        finish();

    }
}