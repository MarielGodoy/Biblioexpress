package com.biblioexpress.dto;

public class PrestamoRequestDTO {
    private String codigoMaterial;
    private int socioId;

    public PrestamoRequestDTO() {
    }

    public String getCodigoMaterial() {
        return codigoMaterial;
    }

    public void setCodigoMaterial(String codigoMaterial) {
        this.codigoMaterial = codigoMaterial;
    }

    public int getSocioId() {
        return socioId;
    }

    public void setSocioId(int socioId) {
        this.socioId = socioId;
    }
}