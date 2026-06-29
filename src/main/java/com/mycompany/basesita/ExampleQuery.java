/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.basesita;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/**
 *
 * @author Yure
 */
public class ExampleQuery {
    public static void ejecutarEjemplo() {
        try (Connection conexion = Conexion.conectar()) {
            
            if (conexion == null){
                System.out.println("No se pudo establecer la conexion");
                return;
            } 
            
            String sql = "SELECT\n" +
            "    a.matricula,\n" +
            "    CONCAT(\n" +
            "        a.nombre, ' ',\n" +
            "        a.apellido_paterno\n" +
            "    ) AS alumno,\n" +
            "    m.nombre AS materia,\n" +
            "    c.parcial_1,\n" +
            "    c.parcial_2,\n" +
            "    c.parcial_3,\n" +
            "    c.promedio\n" +
            "FROM calificaciones c\n" +
            "INNER JOIN alumnos a\n" +
            "    ON c.id_alumno = a.id_alumno\n" +
            "INNER JOIN asignaciones asi\n" +
            "    ON c.id_asignacion = asi.id_asignacion\n" +
            "INNER JOIN materias m\n" +
            "    ON asi.id_materia = m.id_materia\n" +
            "ORDER BY a.nombre, m.nombre;";
            
            try (PreparedStatement ps = conexion.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery()) {
                System.out.println("Resultados de la consulta de ejemplo (tabla escuela_db):");
                while (rs.next()) {
                    String matricula = rs.getString("matricula");
                    String alumno = rs.getString("alumno");
                    String materia = rs.getString("materia");

                    double par1 = rs.getDouble("parcial_1");
                    double par2 = rs.getDouble("parcial_2");
                    double par3 = rs.getDouble("parcial_3");
                    double promedio = rs.getDouble("promedio");

                    System.out.printf(
                        "%s | %s | %s | %.2f | %.2f | %.2f | %.2f%n",
                        matricula,
                        alumno,
                        materia,
                        par1,
                        par2,
                        par3,
                        promedio
                    );
                }
            } catch (SQLException e) {
                System.out.println("Error al ejecutar la consulta: " + e.getMessage());
            }
        } catch (SQLException e) {
            System.out.println("Error al cerrar la conexion " + e.getMessage());
        }
    }
}
