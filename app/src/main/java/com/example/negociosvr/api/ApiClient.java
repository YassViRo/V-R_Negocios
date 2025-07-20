package com.example.negociosvr.api;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {
    private static Retrofit retrofit = null;

    public static Retrofit getClient() {
        if (retrofit == null) {
            OkHttpClient client = new OkHttpClient.Builder()
                    .cookieJar(new MyCookieJar())  // Aquí se guarda la cookie access_token_cookie
                    .build();

            retrofit = new Retrofit.Builder()
                    .baseUrl("https://NegociosVR2025.pythonanywhere.com") // Cambia por la URL real
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }

    // ✅ ESTE MÉTODO ES EL QUE TE FALTABA PARA QUE NO DE ERROR
    public static ApiService getApiService() {
        return getClient().create(ApiService.class);
    }
}
