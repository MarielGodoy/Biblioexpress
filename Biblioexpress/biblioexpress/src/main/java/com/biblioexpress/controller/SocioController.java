package com.biblioexpress.controller;

import com.biblioexpress.dto.DepurarDnisRequestDTO;
import com.biblioexpress.service.PrestamoService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/socios")
public class SocioController {
    private final PrestamoService prestamoService;

    public SocioController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @PostMapping("/depurar-duplicados")
    public ResponseEntity<List<String>> depurarDuplicados(@RequestBody DepurarDnisRequestDTO request) {
        List<String> dnis = (request != null) ? request.getDnis() : null;
        return ResponseEntity.ok(prestamoService.depurarDnisDuplicados(dnis));
    }
}