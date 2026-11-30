package com.biblioexpress.dto;

public class MaterialResponseDTO {
    private String codigo;
    private String titulo;
    private String tipo;
    private String detalle;
    private boolean disponible;

    public MaterialResponseDTO(String codigo, String titulo, String tipo, String detalle, boolean disponible) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.tipo = tipo;
        this.detalle = detalle;
        this.disponible = disponible;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDetalle() {
        return detalle;
    }

    public boolean isDisponible() {
        return disponible;
    }
}