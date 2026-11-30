package com.biblioexpress.controller;

import com.biblioexpress.dto.DevolucionRequestDTO;
import com.biblioexpress.dto.DevolucionResponseDTO;
import com.biblioexpress.dto.PrestamoRequestDTO;
import com.biblioexpress.dto.PrestamoResponseDTO;
import com.biblioexpress.service.PrestamoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {
    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @PostMapping("/prestar")
    public ResponseEntity<PrestamoResponseDTO> prestar(@RequestBody PrestamoRequestDTO request) {
        return ResponseEntity.ok(prestamoService.prestar(request));
    }

    @PostMapping("/devolver")
    public ResponseEntity<DevolucionResponseDTO> devolver(@RequestBody DevolucionRequestDTO request) {
        return ResponseEntity.ok(prestamoService.devolver(request));
    }
}