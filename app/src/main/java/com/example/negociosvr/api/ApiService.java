package com.example.negociosvr.api;

import com.example.negociosvr.model.LoginRequest;
import com.example.negociosvr.model.ResumenDiaResponse;
import com.example.negociosvr.response.LoginResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public interface ApiService {

    @POST("/auth")
    Call<LoginResponse> login(@Body LoginRequest request);

    @GET("/api_resumen_dia")
    Call<ResumenDiaResponse> getResumenDia();
}
