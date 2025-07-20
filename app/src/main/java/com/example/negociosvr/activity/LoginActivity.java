package com.example.negociosvr.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.negociosvr.activity.MainActivity;
import com.example.negociosvr.R;
import com.example.negociosvr.api.ApiClient;
import com.example.negociosvr.api.ApiService;
import com.example.negociosvr.model.LoginRequest;
import com.example.negociosvr.response.LoginResponse;

import java.util.Calendar;
import java.util.TimeZone;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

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

        LoginRequest loginRequest = new LoginRequest(username, password);

        ApiService api = ApiClient.getApiService();
        Call<LoginResponse> call = api.login(loginRequest);

        call.enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful()) {
                    LoginResponse loginResponse = response.body();
                    Toast.makeText(LoginActivity.this, "Login: " + loginResponse.getMsg(), Toast.LENGTH_SHORT).show();

                    // Ir a la siguiente pantalla
                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(LoginActivity.this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                Toast.makeText(LoginActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });

    }
}
