package ar.edu.utn.climalert.repositorios;

import ar.edu.utn.climalert.dominio.Clima;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Repository
public class RepositorioDeClimas {

    private final List<Clima> climas = new ArrayList<>();

    public void guardar(Clima clima) {
        climas.add(clima);
    }

    public Optional<Clima> ultimoRegistrado() {
        if (climas.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(climas.get(climas.size() - 1));
    }

    public List<Clima> todos() {
        return Collections.unmodifiableList(climas);
    }

}
