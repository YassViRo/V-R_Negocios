package com.example.negociosvr.model;

import com.google.gson.annotations.SerializedName;

public class ResumenDiaResponse {

    @SerializedName("ventas_total")
    private double ventas_total;

    @SerializedName("ventas_cantidad")
    private int ventas_cantidad;

    @SerializedName("producto_estrella")
    private String producto_estrella;

    @SerializedName("producto_estrella_cantidad")
    private int producto_estrella_cantidad;

    @SerializedName("mis_consumos_monto")
    private double mis_consumos_monto;

    @SerializedName("mis_consumos_cantidad")
    private int mis_consumos_cantidad;

    @SerializedName("servicio_estrella")
    private String servicio_estrella;

    @SerializedName("servicio_estrella_cantidad")
    private int servicio_estrella_cantidad;

    // Getters
    public double getVentas_total() {
        return ventas_total;
    }

    public int getVentas_cantidad() {
        return ventas_cantidad;
    }

    public String getProducto_estrella() {
        return producto_estrella;
    }

    public int getProducto_estrella_cantidad() {
        return producto_estrella_cantidad;
    }

    public double getMis_consumos_monto() {
        return mis_consumos_monto;
    }

    public int getMis_consumos_cantidad() {
        return mis_consumos_cantidad;
    }

    public String getServicio_estrella() {
        return servicio_estrella;
    }

    public int getServicio_estrella_cantidad() {
        return servicio_estrella_cantidad;
    }
}
