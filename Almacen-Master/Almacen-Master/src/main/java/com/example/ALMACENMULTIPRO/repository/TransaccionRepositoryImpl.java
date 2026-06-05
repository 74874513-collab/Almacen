package com.example.ALMACENMULTIPRO.repository;

import com.example.ALMACENMULTIPRO.model.Transaccion;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TransaccionRepositoryImpl
        implements TransaccionRepository {

    private final List<Transaccion>
            listaTransacciones =
            new ArrayList<>();

    @Override
    public void guardarTransaccion(
            Transaccion transaccion) {

        if (transaccion.getIdTransaccion()
                == null ||
                transaccion.getIdTransaccion()
                        .isEmpty()) {

            transaccion.setIdTransaccion(
                    generarIdTransaccion()
            );
        }

        listaTransacciones.add(
                transaccion
        );
    }

    @Override
    public List<Transaccion>
    listarTransacciones() {

        return listaTransacciones;
    }

    @Override
    public Transaccion buscarTransaccion(
            String id) {

        return listaTransacciones
                .stream()
                .filter(
                        t -> t.getIdTransaccion()
                                .equals(id)
                )
                .findFirst()
                .orElse(null);
    }

    @Override
    public String generarIdTransaccion() {

        int siguiente =
                listaTransacciones.size() + 1;

        return String.format(
                "TR%04d",
                siguiente
        );
    }
}