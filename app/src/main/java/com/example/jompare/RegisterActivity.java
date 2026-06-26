package com.example.jompare;

import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class RegisterActivity extends AppCompatActivity {

    private TextInputLayout tilRegName, tilRegEmail, tilRegPassword;
    private TextInputEditText etRegName, etRegEmail, etRegPassword;
    private MaterialButton btnRegisterSubmit;
    private TextView tvBackToLogin;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        // Inicializar Base de Datos Room
        db = AppDatabase.getDatabase(this);

        // Vincular vistas
        tilRegName = findViewById(R.id.tilRegName);
        tilRegEmail = findViewById(R.id.tilRegEmail);
        tilRegPassword = findViewById(R.id.tilRegPassword);
        etRegName = findViewById(R.id.etRegName);
        etRegEmail = findViewById(R.id.etRegEmail);
        etRegPassword = findViewById(R.id.etRegPassword);
        btnRegisterSubmit = findViewById(R.id.btnRegisterSubmit);
        tvBackToLogin = findViewById(R.id.tvBackToLogin);

        // Manejo de márgenes EdgeToEdge respetando los 24dp laterales
        View mainView = findViewById(R.id.mainRegister);
        if (mainView != null) {
            int paddingInPx = (int) (24 * getResources().getDisplayMetrics().density);
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left + paddingInPx, systemBars.top + paddingInPx,
                        systemBars.right + paddingInPx, systemBars.bottom + paddingInPx);
                return insets;
            });
        }

        // Regresar al Login mediante el texto inferior
        tvBackToLogin.setOnClickListener(v -> finish());

        // Procesar el registro de usuario
        btnRegisterSubmit.setOnClickListener(v -> {
            if (validateRegisterInputs()) {
                String nombre = etRegName.getText().toString().trim();
                String email = etRegEmail.getText().toString().trim();
                String password = etRegPassword.getText().toString().trim();

                // Comprobar si el correo ya está registrado en Room
                Usuario existingUser = db.usuarioDao().obtenerUsuarioPorCorreo(email);

                if (existingUser != null) {
                    tilRegEmail.setError("Este correo electrónico ya está registrado");
                } else {
                    // Crear entidad e insertar en Room
                    Usuario nuevoUsuario = new Usuario(nombre, email, password);
                    db.usuarioDao().registrarUsuario(nuevoUsuario);

                    Toast.makeText(RegisterActivity.this, "¡Usuario registrado con éxito!", Toast.LENGTH_SHORT).show();

                    // Cerrar pantalla y regresar al Login listo para ingresar
                    finish();
                }
            }
        });
    }

    private boolean validateRegisterInputs() {
        String nombre = etRegName.getText().toString().trim();
        String email = etRegEmail.getText().toString().trim();
        String password = etRegPassword.getText().toString().trim();
        boolean isValid = true;

        if (nombre.isEmpty()) {
            tilRegName.setError("El nombre completo no puede estar vacío");
            isValid = false;
        } else {
            tilRegName.setError(null);
        }

        if (email.isEmpty()) {
            tilRegEmail.setError("El correo electrónico no puede estar vacío");
            isValid = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilRegEmail.setError("Por favor, ingresa un correo electrónico válido");
            isValid = false;
        } else {
            tilRegEmail.setError(null);
        }

        if (password.isEmpty()) {
            tilRegPassword.setError("La contraseña no puede estar vacía");
            isValid = false;
        } else if (password.length() < 6) {
            tilRegPassword.setError("La contraseña debe tener al menos 6 caracteres");
            isValid = false;
        } else {
            tilRegPassword.setError(null);
        }

        return isValid;
    }
}