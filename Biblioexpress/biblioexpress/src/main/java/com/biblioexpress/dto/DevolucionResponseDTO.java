package com.biblioexpress.dto;

public class DevolucionResponseDTO {
    private String codigoMaterial;
    private int socioId;
    private int diasAtraso;
    private String estrategiaAplicada;
    private double multaBase;
    private double multaFinal;
    private boolean disponible;

    public DevolucionResponseDTO(String codigoMaterial, int socioId, int diasAtraso,
                                 String estrategiaAplicada, double multaBase,
                                 double multaFinal, boolean disponible) {
        this.codigoMaterial = codigoMaterial;
        this.socioId = socioId;
        this.diasAtraso = diasAtraso;
        this.estrategiaAplicada = estrategiaAplicada;
        this.multaBase = multaBase;
        this.multaFinal = multaFinal;
        this.disponible = disponible;
    }

    public String getCodigoMaterial() {
        return codigoMaterial;
    }

    public int getSocioId() {
        return socioId;
    }

    public int getDiasAtraso() {
        return diasAtraso;
    }

    public String getEstrategiaAplicada() {
        return estrategiaAplicada;
    }

    public double getMultaBase() {
        return multaBase;
    }

    public double getMultaFinal() {
        return multaFinal;
    }

    public boolean isDisponible() {
        return disponible;
    }
}