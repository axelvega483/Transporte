package com.Mandrille.Transporte.interfaz;

import com.Mandrille.Transporte.entity.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioInterface {

    public Usuario guardar(Usuario usuario);

    public Optional<Usuario> obtener(Integer id);

    public List<Usuario> listar();
}
