package com.biblioexpress.dto;

import java.util.List;

public class DepurarDnisRequestDTO {
    private List<String> dnis;

    public DepurarDnisRequestDTO() {
    }

    public List<String> getDnis() {
        return dnis;
    }

    public void setDnis(List<String> dnis) {
        this.dnis = dnis;
    }
}