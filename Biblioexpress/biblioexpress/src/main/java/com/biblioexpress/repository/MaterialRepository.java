package com.biblioexpress.repository;

import com.biblioexpress.model.Libro;
import com.biblioexpress.model.Material;
import com.biblioexpress.model.Revista;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Repository;

@Repository
public class MaterialRepository {
    private final Map<String, Material> materialesPorCodigo = new HashMap<>();

    public MaterialRepository() {
        guardar(new Libro("LIB-01", "Clean Code", true, "Robert C. Martin"));
        guardar(new Libro("LIB-02", "DDD", true, "Eric Evans"));
        guardar(new Revista("REV-01", "National Geographic", true, 245));
        guardar(new Revista("REV-02", "Muy Interesante", false, 512));
    }

    public void guardar(Material material) {
        materialesPorCodigo.put(material.getCodigo(), material);
    }

    public Material buscarPorCodigo(String codigo) {
        return materialesPorCodigo.get(codigo);
    }

    public List<Material> buscarTodos() {
        return new ArrayList<>(materialesPorCodigo.values());
    }
}