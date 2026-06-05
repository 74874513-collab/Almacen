package com.example.ALMACENMULTIPRO.repository;

import com.example.ALMACENMULTIPRO.model.Producto;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductoRepositoryImpl implements ProductoRepository {

    private final List<Producto> listaProductos = new ArrayList<>();

    @Override
    public void guardarProducto(Producto producto) {

        if (producto.getProdEstado() == null ||
                producto.getProdEstado().isBlank()) {
            producto.setProdEstado("Activo");
        }

        if (producto.getId_Producto() == null ||
                producto.getId_Producto().isEmpty()) {
            producto.setId_Producto(generarIdProducto());
        }

        listaProductos.add(producto);
    }

    @Override
    public List<Producto> listarProductos() {
        return listaProductos;
    }

    @Override
    public Producto buscarProducto(String id) {
        return listaProductos.stream()
                .filter(p -> p.getId_Producto().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void cambiarEstadoProducto(String id) {

        Producto producto = buscarProducto(id);

        if (producto != null) {

            if ("Activo".equalsIgnoreCase(producto.getProdEstado())) {
                producto.setProdEstado("Inactivo");
            } else {
                producto.setProdEstado("Activo");
            }
        }
    }

    @Override
    public void actualizarProducto(Producto producto) {

        Producto existente = buscarProducto(producto.getId_Producto());

        if (existente != null) {
            existente.setProdCategoria(producto.getProdCategoria());
            existente.setStock(producto.getStock());
            existente.setProdDescripcion(producto.getProdDescripcion());
        }
    }

    @Override
    public String generarIdProducto() {
        return String.format("P%04d", listaProductos.size() + 1);
    }
}