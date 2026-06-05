package com.example.ALMACENMULTIPRO.model;

public class Categoria {

    private String Id_Categoria;
    private String catNombre;
    private String catEstado;
    private String catDescripcion;

    public Categoria() {
    }

    public Categoria(String id_Categoria, String catNombre, String catEstado, String catDescripcion) {

        Id_Categoria = id_Categoria;
        this.catNombre = catNombre;
        this.catEstado = catEstado;
        this.catDescripcion = catDescripcion;
    }

    public String getId_Categoria() {

        return Id_Categoria;
    }

    public void setId_Categoria(String id_Categoria) {

        Id_Categoria = id_Categoria;
    }

    public String getCatNombre() {

        return catNombre;
    }

    public void setCatNombre(String catNombre) {

        this.catNombre = catNombre;
    }

    public String getCatEstado() {
        return catEstado;
    }

    public String getCatDescripcion() {
        return catDescripcion;
    }

    public void setCatEstado(String catEstado) {
        this.catEstado = catEstado;
    }

    public void setCatDescripcion(String catDescripcion) {
        this.catDescripcion = catDescripcion;
    }
}