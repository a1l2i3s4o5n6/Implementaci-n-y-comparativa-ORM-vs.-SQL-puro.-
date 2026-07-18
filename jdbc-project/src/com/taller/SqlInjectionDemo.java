package com.taller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class SqlInjectionDemo {

    public static void main(String[] args) {
        String nombreBuscado = "' OR '1'='1";

        System.out.println("=== SQL INJECTION - CODIGO VULNERABLE ===");
        buscarVulnerable(nombreBuscado);

        System.out.println("\n=== SQL INJECTION - CODIGO SEGURO (PreparedStatement) ===");
        buscarSeguro(nombreBuscado);

        System.out.println("\n=== BUSQUEDA NORMAL (PreparedStatement) ===");
        buscarSeguro("Producto 1");
    }

    public static void buscarVulnerable(String nombre) {
        String sql = "SELECT * FROM producto WHERE nombre='" + nombre + "'";

        System.out.println("SQL generada: " + sql);
        System.out.println("RESULTADO:");

        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            int contador = 0;
            while (rs.next()) {
                contador++;
                if (contador <= 5) {
                    System.out.println("  " + rs.getInt("id") + " " +
                            rs.getString("nombre") + " " +
                            rs.getDouble("precio"));
                }
            }
            System.out.println("Total registros devueltos: " + contador);
            if (contador > 1) {
                System.out.println("*** VULNERABILIDAD: Se devolvieron TODOS los registros ***");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void buscarSeguro(String nombre) {
        String sql = "SELECT * FROM producto WHERE nombre = ?";

        System.out.println("SQL con parametro: " + sql);
        System.out.println("Valor inyectado: " + nombre);
        System.out.println("RESULTADO:");

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ResultSet rs = ps.executeQuery();

            int contador = 0;
            while (rs.next()) {
                contador++;
                System.out.println("  " + rs.getInt("id") + " " +
                        rs.getString("nombre") + " " +
                        rs.getDouble("precio"));
            }
            System.out.println("Total registros devueltos: " + contador);
            if (contador == 0) {
                System.out.println("*** SEGURO: La inyeccion SQL no funcionó ***");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
