package com.example.fashionflow;

import com.example.fashionflow.entity.Usuario;
import com.example.fashionflow.entity.Producto;
import com.example.fashionflow.repository.UsuarioRepository;
import com.example.fashionflow.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class FashionflowApplication {

    public static void main(String[] args) {
        SpringApplication.run(FashionflowApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData(UsuarioRepository userRepo, ProductoRepository prodRepo) {
        return args -> {
            
            if (userRepo.count() == 0) {
                Usuario user = new Usuario();
                user.setNombre("Estudiante de Prueba");
                user.setEmail("prueba@fashionflow.com");
                userRepo.save(user);
                System.out.println("✅ Usuario guardado en XAMPP");
            }

            if (prodRepo.count() == 0) {
                Producto prod = new Producto();
                prod.setNombre("Chaqueta de Cuero");
                prod.setPrecio(89.90);
                prodRepo.save(prod);
                System.out.println("✅ Producto guardado en XAMPP");
            }
        };
    }
}