package com.Mandrille.Transporte.service;

import com.Mandrille.Transporte.entity.Usuario;
import com.Mandrille.Transporte.repository.UsuarioRepository;
import com.Mandrille.Transporte.interfaz.UsuarioInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class UsuarioService implements UsuarioInterface {

    private final UsuarioRepository repo;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UsuarioService(UsuarioRepository repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        usuario.setFechaRegistro(LocalDateTime.now());
        usuario.setFechaModificacion(LocalDateTime.now());
        return repo.save(usuario);
    }

    @Override
    public Optional<Usuario> obtener(Integer id) {
        return repo.findById(id);
    }

    @Override
    public List<Usuario> listar() {
        return repo.findAll();
    }

    public Optional<Usuario> findByUsername(String username) {
        return repo.findByUsername(username);
    }

    public void editar(Usuario usuario) {
        repo.findById(usuario.getId()).ifPresent(u -> {
            if (!usuario.getUsername().isEmpty()) {
                u.setUsername(usuario.getUsername());
            }
            if (!usuario.getPassword().isEmpty()) {
                u.setPassword(passwordEncoder.encode(usuario.getPassword()));
            }
            u.setFechaModificacion(LocalDateTime.now());
            repo.save(u);
        });
    }
}
