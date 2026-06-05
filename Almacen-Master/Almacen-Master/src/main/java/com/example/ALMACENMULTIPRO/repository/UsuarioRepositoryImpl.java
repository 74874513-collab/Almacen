package com.example.ALMACENMULTIPRO.repository;

import com.example.ALMACENMULTIPRO.model.Usuario;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UsuarioRepositoryImpl implements UsuarioRepository {

    private final List<Usuario> listaUsuarios = new ArrayList<>();

    public UsuarioRepositoryImpl() {

        Usuario admin = new Usuario();

        admin.setId_Usuario("72391910");
        admin.setUsuNombre("Dueño del Almacén");
        admin.setUsuCorreo("sistemaalmacen8080@gmail.com");
        admin.setUsuContraseña("1234");
        admin.setUsuRol("Dueño");
        admin.setUsuEstado("Activo");
        admin.setUsuDescripcion("Usuario principal del sistema.");

        listaUsuarios.add(admin);
    }

    @Override
    public void guardarUsuario(Usuario usuario) {

        listaUsuarios.add(usuario);
    }

    @Override
    public List<Usuario> listarUsuarios() {
        return listaUsuarios;
    }

    @Override
    public Usuario buscarUsuario(String id) {
        return listaUsuarios.stream()
                .filter(u -> u.getId_Usuario().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void cambiarEstadoUsuario(String id) {

        Usuario usuario = buscarUsuario(id);

        if (usuario != null) {

            if ("Activo".equalsIgnoreCase(usuario.getUsuEstado())) {
                usuario.setUsuEstado("Inactivo");
            } else {
                usuario.setUsuEstado("Activo");
            }
        }
    }

    @Override
    public void actualizarUsuario(Usuario usuario) {

        Usuario existente = buscarUsuario(usuario.getId_Usuario());

        if (existente != null) {
            existente.setUsuCorreo(usuario.getUsuCorreo());
            existente.setUsuContraseña(usuario.getUsuContraseña());
            existente.setUsuRol(usuario.getUsuRol());
            existente.setUsuDescripcion(usuario.getUsuDescripcion());
        }
    }
}