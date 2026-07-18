package com.taller;

import com.taller.entity.Producto;
import com.taller.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

import java.util.List;

@SpringBootApplication
@EntityScan("com.taller.entity")
public class TallerOrmApplication implements CommandLineRunner {

    private final ProductoRepository productoRepository;

    public TallerOrmApplication(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(TallerOrmApplication.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("\n========================================");
        System.out.println("  CRUD CON SPRING DATA JPA");
        System.out.println("========================================\n");

        System.out.println("=== LISTAR PRODUCTOS (Spring Data JPA) ===");
        long inicio = System.nanoTime();
        List<Producto> lista = productoRepository.findAll();
        long fin = System.nanoTime();

        for (Producto p : lista) {
            System.out.println(p.getId() + " " + p.getNombre() + " " + p.getPrecio());
        }
        System.out.println("\nTiempo listar (Spring Data JPA): " + (fin - inicio) + " ns");

        System.out.println("\n=== CREAR PRODUCTO ===");
        Producto nuevo = new Producto("Teclado Mecanico", 129.99);
        productoRepository.save(nuevo);
        System.out.println("Producto creado: " + nuevo.getNombre());

        System.out.println("\n=== ELIMINAR PRODUCTO (id=99) ===");
        productoRepository.deleteById(99);
        System.out.println("Producto con id 99 eliminado.");

        System.out.println("\n=== LISTAR DESPUES DE CAMBIOS ===");
        long inicio2 = System.nanoTime();
        List<Producto> lista2 = productoRepository.findAll();
        long fin2 = System.nanoTime();

        for (Producto p : lista2) {
            System.out.println(p.getId() + " " + p.getNombre() + " " + p.getPrecio());
        }
        System.out.println("\nTiempo listar post-cambios (Spring Data JPA): " + (fin2 - inicio2) + " ns");

        System.out.println("\n========================================");
        System.out.println("  FIN DE LA DEMOSTRACION");
        System.out.println("========================================");
    }
}
