package com.example.negociosvr.model;

public class DashboardCardItem {
    private String titulo;
    private String valor;
    private String detalle;

    public DashboardCardItem(String titulo, String valor, String detalle) {
        this.titulo = titulo;
        this.valor = valor;
        this.detalle = detalle;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getValor() {
        return valor;
    }

    public String getDetalle() {
        return detalle;
    }
}
