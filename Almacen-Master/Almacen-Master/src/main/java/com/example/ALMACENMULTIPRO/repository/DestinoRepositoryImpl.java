package com.example.ALMACENMULTIPRO.repository;

import com.example.ALMACENMULTIPRO.model.Destino;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DestinoRepositoryImpl implements DestinoRepository {

    private final List<Destino> listaDestinos = new ArrayList<>();

    @Override
    public void guardarDestino(Destino destino) {

        if (destino.getDesEstado() == null ||
                destino.getDesEstado().isBlank()) {
            destino.setDesEstado("Activo");
        }

        listaDestinos.add(destino);
    }

    @Override
    public List<Destino> listarDestinos() {
        return listaDestinos;
    }

    @Override
    public Destino buscarDestino(String id) {
        return listaDestinos.stream()
                .filter(d -> d.getIdDestino().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void actualizarDestino(Destino destino) {

        Destino existente = buscarDestino(destino.getIdDestino());

        if (existente != null) {
            existente.setDesDireccion(destino.getDesDireccion());
            existente.setDesDescripcion(destino.getDesDescripcion());
            existente.setDesResponsable(
                    destino.getDesResponsable());
        }
    }

    @Override
    public void cambiarEstadoDestino(String id) {

        Destino destino = buscarDestino(id);

        if (destino != null) {

            if ("Activo".equalsIgnoreCase(destino.getDesEstado())) {
                destino.setDesEstado("Inactivo");
            } else {
                destino.setDesEstado("Activo");
            }
        }
    }
}