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

public class LoginActivity extends AppCompatActivity {

    private TextInputLayout tilEmail, tilPassword;
    private TextInputEditText etEmail, etPassword;
    private MaterialButton btnLogin;

    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        tilEmail = findViewById(R.id.tilEmail);
        tilPassword = findViewById(R.id.tilPassword);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        btnLogin = findViewById(R.id.btnLogin);

        TextView tvRegister = findViewById(R.id.tvGoToRegister);

        db = Room.databaseBuilder(
                getApplicationContext(),
                AppDatabase.class,
                "jompare_db"
        ).allowMainThreadQueries().build();

        btnLogin.setOnClickListener(v -> login());

        tvRegister.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
        });

    }

    private void login() {

        tilEmail.setError(null);
        tilPassword.setError(null);

        String correo = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if(correo.isEmpty()){
            tilEmail.setError("Ingrese el correo");
            return;
        }

        if(!Patterns.EMAIL_ADDRESS.matcher(correo).matches()){
            tilEmail.setError("Correo inválido");
            return;
        }

        if(password.isEmpty()){
            tilPassword.setError("Ingrese la contraseña");
            return;
        }

        if(password.length()<6){
            tilPassword.setError("La contraseña debe tener mínimo 6 caracteres");
            return;
        }

        Usuario usuario = db.usuarioDao().login(correo,password);

        if(usuario==null){

            Toast.makeText(this,
                    "Correo o contraseña incorrectos",
                    Toast.LENGTH_SHORT).show();

            return;
        }

        Toast.makeText(this,
                "Bienvenido "+usuario.getNombre(),
                Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(LoginActivity.this, MainActivity.class);

        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                Intent.FLAG_ACTIVITY_CLEAR_TASK);

        startActivity(intent);

        finish();

    }

}