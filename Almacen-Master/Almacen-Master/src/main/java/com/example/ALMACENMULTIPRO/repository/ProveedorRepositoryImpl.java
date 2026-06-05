package com.example.ALMACENMULTIPRO.repository;

import com.example.ALMACENMULTIPRO.model.Proveedor;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProveedorRepositoryImpl implements ProveedorRepository {

    private final List<Proveedor> listaProveedores = new ArrayList<>();

    @Override
    public void guardarProveedor(Proveedor proveedor) {

        if (proveedor.getProvEstado() == null ||
                proveedor.getProvEstado().isBlank()) {
            proveedor.setProvEstado("Activo");
        }

        listaProveedores.add(proveedor);
    }

    @Override
    public List<Proveedor> listarProveedores() {
        return listaProveedores;
    }

    @Override
    public Proveedor buscarProveedor(String id) {
        return listaProveedores.stream()
                .filter(p -> p.getId_Proveedor().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void actualizarProveedor(Proveedor proveedor) {

        Proveedor existente = buscarProveedor(proveedor.getId_Proveedor());

        if (existente != null) {
            existente.setProvDireccion(proveedor.getProvDireccion());
            existente.setProvDescripcion(proveedor.getProvDescripcion());
            existente.setProRubro(
                    proveedor.getProRubro()
            );
        }
    }

    @Override
    public void cambiarEstadoProveedor(String id) {

        Proveedor proveedor = buscarProveedor(id);

        if (proveedor != null) {

            if ("Activo".equalsIgnoreCase(proveedor.getProvEstado())) {
                proveedor.setProvEstado("Inactivo");
            } else {
                proveedor.setProvEstado("Activo");
            }
        }
    }
}