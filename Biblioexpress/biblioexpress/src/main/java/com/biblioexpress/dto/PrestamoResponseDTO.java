package com.biblioexpress.dto;

public class PrestamoResponseDTO {
    private String codigoMaterial;
    private String tituloMaterial;
    private boolean disponible;
    private int socioId;
    private String nombreSocio;
    private String mensaje;

    public PrestamoResponseDTO(String codigoMaterial, String tituloMaterial, boolean disponible,
                               int socioId, String nombreSocio, String mensaje) {
        this.codigoMaterial = codigoMaterial;
        this.tituloMaterial = tituloMaterial;
        this.disponible = disponible;
        this.socioId = socioId;
        this.nombreSocio = nombreSocio;
        this.mensaje = mensaje;
    }

    public String getCodigoMaterial() {
        return codigoMaterial;
    }

    public String getTituloMaterial() {
        return tituloMaterial;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public int getSocioId() {
        return socioId;
    }

    public String getNombreSocio() {
        return nombreSocio;
    }

    public String getMensaje() {
        return mensaje;
    }
}