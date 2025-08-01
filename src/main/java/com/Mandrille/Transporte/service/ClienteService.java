package com.Mandrille.Transporte.service;

import com.Mandrille.Transporte.entity.Cliente;
import com.Mandrille.Transporte.interfaz.ClienteInterfaz;
import com.Mandrille.Transporte.repository.ClienteRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteService implements ClienteInterfaz {

    @Autowired
    private ClienteRepository repo;

    @Override
    public Cliente guardar(Cliente cliente) {
        cliente.setFechaRegistro(LocalDateTime.now());
        return repo.save(cliente);
    }

    @Override
    public void eliminar(Integer id) {
        Optional<Cliente> clienteOpt = obtener(id);
        if (clienteOpt.isPresent()) {
            Cliente cliente = clienteOpt.get();
            cliente.setActivo(Boolean.FALSE);
            repo.save(cliente);
        }
    }

    @Override
    public Optional<Cliente> obtener(Integer id) {
        return repo.findById(id);
    }

    @Override
    public List<Cliente> listar() {
        return repo.findAll();
    }
 public void editar(Cliente cliente) {
        Optional<Cliente> original = repo.findById(cliente.getId());
        if (original.isPresent()) {
            Cliente c = original.get();
            if (!cliente.getNombre().isEmpty()) {
                c.setNombre(cliente.getNombre());
            }
            if (!cliente.getApellido().isEmpty()) {
                c.setApellido(cliente.getApellido());
            }
            if (!cliente.getEmail().isEmpty()) {
                c.setEmail(cliente.getEmail());
            }
            if (!cliente.getTelefono().isEmpty()) {
                c.setTelefono(cliente.getTelefono());
            }
            if(!cliente.getActivo()){
                c.setActivo(Boolean.TRUE);
            }
            c.setFechaModificacion(LocalDateTime.now());
            repo.save(c);
        }
    }
}
