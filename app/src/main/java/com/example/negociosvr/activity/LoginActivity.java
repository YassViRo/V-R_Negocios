package com.example.negociosvr.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.negociosvr.R;

import java.util.Calendar;
import java.util.TimeZone;

public class LoginActivity extends AppCompatActivity {

    private EditText usernameEditText;
    private EditText passwordEditText;
    private Button loginButton;
    private TextView errorText;
    private ImageView backgroundImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        usernameEditText = findViewById(R.id.usernameEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        loginButton = findViewById(R.id.loginButton);
        errorText = findViewById(R.id.errorText);
        backgroundImage = findViewById(R.id.backgroundImage);

        aplicarFondoSegunHora();

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                iniciarSesion();
            }
        });
    }

    private void aplicarFondoSegunHora() {
        TimeZone peruTz = TimeZone.getTimeZone("America/Lima");
        Calendar calendar = Calendar.getInstance(peruTz);
        int hora = calendar.get(Calendar.HOUR_OF_DAY);

        int fondo;
        if (hora >= 6 && hora < 12) {
            fondo = R.drawable.fondo_manana;
        } else if (hora >= 12 && hora < 18) {
            fondo = R.drawable.fondo_tarde;
        } else {
            fondo = R.drawable.fondo_noche;
        }

        backgroundImage.setImageResource(fondo);
    }


    private void iniciarSesion() {
        String username = usernameEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            errorText.setText("Todos los campos son obligatorios");
            errorText.setVisibility(View.VISIBLE);
            return;
        }

        // Aquí se implementará Retrofit para hacer la solicitud POST
        Toast.makeText(this, "Enviando datos: " + username, Toast.LENGTH_SHORT).show();
    }
}
