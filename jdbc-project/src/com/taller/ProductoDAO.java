package com.taller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductoDAO {

    public void listar() {
        String sql = "SELECT * FROM producto";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                        rs.getString("nombre") + " " +
                        rs.getDouble("precio"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void guardar(Producto p) {
        String sql = "INSERT INTO producto(nombre, precio) VALUES(?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.executeUpdate();

            System.out.println("Producto creado: " + p.getNombre());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM producto WHERE id = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Producto con id " + id + " eliminado.");
            } else {
                System.out.println("No se encontro producto con id " + id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        ProductoDAO dao = new ProductoDAO();

        System.out.println("=== LISTAR PRODUCTOS (JDBC) ===");
        long inicio = System.nanoTime();
        dao.listar();
        long fin = System.nanoTime();
        System.out.println("\nTiempo listar (JDBC): " + (fin - inicio) + " ns");

        System.out.println("\n=== CREAR PRODUCTO ===");
        Producto nuevo = new Producto("Mouse Gamer", 59.99);
        dao.guardar(nuevo);

        System.out.println("\n=== ELIMINAR PRODUCTO (id=100) ===");
        dao.eliminar(100);

        System.out.println("\n=== LISTAR DESPUES DE CAMBIOS ===");
        long inicio2 = System.nanoTime();
        dao.listar();
        long fin2 = System.nanoTime();
        System.out.println("\nTiempo listar post-cambios (JDBC): " + (fin2 - inicio2) + " ns");
    }
}
