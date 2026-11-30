package com.biblioexpress.service;

import com.biblioexpress.dto.DevolucionRequestDTO;
import com.biblioexpress.dto.DevolucionResponseDTO;
import com.biblioexpress.dto.MaterialResponseDTO;
import com.biblioexpress.dto.PrestamoRequestDTO;
import com.biblioexpress.dto.PrestamoResponseDTO;
import com.biblioexpress.model.Libro;
import com.biblioexpress.model.Material;
import com.biblioexpress.model.Revista;
import com.biblioexpress.model.Socio;
import com.biblioexpress.repository.MaterialRepository;
import com.biblioexpress.repository.SocioRepository;
import com.biblioexpress.strategy.MultaCampania;
import com.biblioexpress.strategy.MultaFinDeSemana;
import com.biblioexpress.strategy.MultaNormal;
import com.biblioexpress.strategy.MultaStrategy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.stereotype.Service;

@Service
public class PrestamoService {
    private final MaterialRepository materialRepository;
    private final SocioRepository socioRepository;
    private MultaStrategy estrategiaActiva = new MultaNormal();

    public PrestamoService(MaterialRepository materialRepository, SocioRepository socioRepository) {
        this.materialRepository = materialRepository;
        this.socioRepository = socioRepository;
    }

    public PrestamoResponseDTO prestar(PrestamoRequestDTO request) {
        if (request == null || request.getCodigoMaterial() == null || request.getCodigoMaterial().isBlank()) {
            throw new IllegalArgumentException("El codigo del material es obligatorio");
        }

        Socio socio = socioRepository.buscarPorId(request.getSocioId());
        if (socio == null) {
            throw new IllegalArgumentException("Socio no encontrado con id: " + request.getSocioId());
        }

        Material material = materialRepository.buscarPorCodigo(request.getCodigoMaterial());
        if (material == null) {
            throw new IllegalArgumentException("Material no encontrado con codigo: " + request.getCodigoMaterial());
        }

        if (!material.isDisponible()) {
            throw new IllegalStateException("El material ya se encuentra prestado");
        }

        material.setDisponible(false);
        materialRepository.guardar(material);

        return new PrestamoResponseDTO(
                material.getCodigo(),
                material.getTitulo(),
                material.isDisponible(),
                socio.getId(),
                socio.getNombre(),
                "Prestamo registrado correctamente"
        );
    }

    public DevolucionResponseDTO devolver(DevolucionRequestDTO request) {
        if (request == null || request.getCodigoMaterial() == null || request.getCodigoMaterial().isBlank()) {
            throw new IllegalArgumentException("El codigo del material es obligatorio");
        }
        if (request.getDiasAtraso() < 0) {
            throw new IllegalArgumentException("Los dias de atraso no pueden ser negativos");
        }

        Socio socio = socioRepository.buscarPorId(request.getSocioId());
        if (socio == null) {
            throw new IllegalArgumentException("Socio no encontrado con id: " + request.getSocioId());
        }

        Material material = materialRepository.buscarPorCodigo(request.getCodigoMaterial());
        if (material == null) {
            throw new IllegalArgumentException("Material no encontrado con codigo: " + request.getCodigoMaterial());
        }

        MultaStrategy estrategia = resolverEstrategia(request.getTipoMulta());
        double multaBase = estrategia.calcular(request.getDiasAtraso());
        double multaFinal = socio.aplicarBeneficio(multaBase);

        material.setDisponible(true);
        materialRepository.guardar(material);

        return new DevolucionResponseDTO(
                material.getCodigo(),
                socio.getId(),
                request.getDiasAtraso(),
                estrategia.getClass().getSimpleName(),
                multaBase,
                multaFinal,
                material.isDisponible()
        );
    }

    public List<MaterialResponseDTO> obtenerDisponibles() {
        List<Material> todos = materialRepository.buscarTodos();
        List<MaterialResponseDTO> disponibles = new ArrayList<>();

        for (Material m : todos) {
            if (m.isDisponible()) {
                disponibles.add(mapearMaterial(m));
            }
        }

        return disponibles;
    }

    public List<String> depurarDnisDuplicados(List<String> dnis) {
        List<String> resultado = new ArrayList<>();
        if (dnis == null) {
            return resultado;
        }

        Set<String> vistos = new HashSet<>();
        for (String dni : dnis) {
            if (dni != null && !dni.isBlank() && vistos.add(dni.trim())) {
                resultado.add(dni.trim());
            }
        }

        return resultado;
    }

    private MultaStrategy resolverEstrategia(String tipoMulta) {
        if (tipoMulta == null || tipoMulta.isBlank()) {
            return estrategiaActiva;
        }
        String normalizado = tipoMulta.trim().toUpperCase();
        if ("NORMAL".equals(normalizado)) {
            estrategiaActiva = new MultaNormal();
        } else if ("CAMPANIA".equals(normalizado) || "CAMPAÑA".equals(normalizado)) {
            estrategiaActiva = new MultaCampania();
        } else if ("FIN_DE_SEMANA".equals(normalizado) || "FINDESEMANA".equals(normalizado)) {
            estrategiaActiva = new MultaFinDeSemana();
        } else {
            throw new IllegalArgumentException("Tipo de multa no valido: " + tipoMulta);
        }
        return estrategiaActiva;
    }

    private MaterialResponseDTO mapearMaterial(Material m) {
        if (m instanceof Libro) {
            Libro libro = (Libro) m;
            return new MaterialResponseDTO(
                    libro.getCodigo(),
                    libro.getTitulo(),
                    "Libro",
                    "Autor: " + libro.getAutor(),
                    libro.isDisponible()
            );
        } else if (m instanceof Revista) {
            Revista revista = (Revista) m;
            return new MaterialResponseDTO(
                    revista.getCodigo(),
                    revista.getTitulo(),
                    "Revista",
                    "Edicion: " + revista.getNumeroEdicion(),
                    revista.isDisponible()
            );
        }
        return new MaterialResponseDTO(
                m.getCodigo(),
                m.getTitulo(),
                "Material",
                "",
                m.isDisponible()
        );
    }
}