package com.Mandrille.Transporte;

import com.Mandrille.Transporte.entity.Usuario;
import com.Mandrille.Transporte.service.UsuarioService;
import java.awt.Desktop;
import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.event.EventListener;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class TransporteApplication {

    public static void main(String[] args) {
        SpringApplication.run(TransporteApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(UsuarioService usuarioService, PasswordEncoder passwordEncoder) {
        return args -> {
            List<Usuario> usuarios = usuarioService.listar();
            if (usuarios.isEmpty()) {
                Usuario usuarioADMIN = new Usuario();
                usuarioADMIN.setUsername("admin");
                usuarioADMIN.setPassword("admin");
                usuarioADMIN.setFechaRegistro(LocalDateTime.now());
                usuarioADMIN.setFechaModificacion(LocalDateTime.now());

                usuarioService.guardar(usuarioADMIN);
                System.out.println("Usuario administrador inicializado con éxito.");
                System.out.println("Password ADMIN codificado: " + usuarioADMIN.getPassword());
            }
        };
    }
}
