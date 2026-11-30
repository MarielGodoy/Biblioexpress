package com.biblioexpress.repository;

import com.biblioexpress.model.Socio;
import com.biblioexpress.model.SocioPremium;
import com.biblioexpress.model.SocioRegular;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Repository;

@Repository
public class SocioRepository {
    private final Map<Integer, Socio> sociosPorId = new HashMap<>();

    public SocioRepository() {
        guardar(new SocioRegular(1, "Ana Gomez"));
        guardar(new SocioPremium(2, "Carlos Perez"));
        guardar(new SocioRegular(3, "Lucia Fernandez"));
    }

    public void guardar(Socio socio) {
        sociosPorId.put(socio.getId(), socio);
    }

    public Socio buscarPorId(int id) {
        return sociosPorId.get(id);
    }

    public List<Socio> buscarTodos() {
        return new ArrayList<>(sociosPorId.values());
    }
}