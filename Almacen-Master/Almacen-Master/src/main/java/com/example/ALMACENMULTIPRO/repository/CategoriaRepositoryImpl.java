package com.example.ALMACENMULTIPRO.repository;

import com.example.ALMACENMULTIPRO.model.Categoria;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CategoriaRepositoryImpl implements CategoriaRepository {

    private final List<Categoria> listaCategorias = new ArrayList<>();

    @Override
    public void guardarCategoria(Categoria categoria) {

        if (categoria.getCatEstado() == null ||
                categoria.getCatEstado().isBlank()) {
            categoria.setCatEstado("Activo");
        }

        if (categoria.getId_Categoria() == null ||
                categoria.getId_Categoria().isEmpty()) {

            categoria.setId_Categoria(generarIdCategoria());
            listaCategorias.add(categoria);
            return;
        }

        actualizarCategoria(categoria);
    }

    @Override
    public List<Categoria> listarCategorias() {
        return listaCategorias;
    }

    @Override
    public Categoria buscarCategoria(String id) {
        return listaCategorias.stream()
                .filter(c -> c.getId_Categoria().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void cambiarEstadoCategoria(String id) {

        Categoria categoria = buscarCategoria(id);

        if (categoria != null) {

            if ("Activo".equalsIgnoreCase(categoria.getCatEstado())) {
                categoria.setCatEstado("Inactivo");
            } else {
                categoria.setCatEstado("Activo");
            }
        }
    }

    @Override
    public void actualizarCategoria(
            Categoria categoria) {

        Categoria existente =
                buscarCategoria(
                        categoria.getId_Categoria()
                );

        if(existente == null){

            throw new RuntimeException(
                    "Categoría no encontrada."
            );
        }

        existente.setCatDescripcion(
                categoria.getCatDescripcion()
        );
    }
    @Override
    public String generarIdCategoria() {
        return String.format("C%04d", listaCategorias.size() + 1);
    }
}