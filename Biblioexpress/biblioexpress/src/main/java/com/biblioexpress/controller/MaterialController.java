package com.biblioexpress.controller;

import com.biblioexpress.dto.MaterialResponseDTO;
import com.biblioexpress.service.PrestamoService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/materiales")
public class MaterialController {
    private final PrestamoService prestamoService;

    public MaterialController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<MaterialResponseDTO>> obtenerDisponibles() {
        return ResponseEntity.ok(prestamoService.obtenerDisponibles());
    }
}