package com.mycompany.evidenciacrudproyectomedicoweb.dao;

import com.mycompany.evidenciacrudproyectomedicoweb.conexion.ConexionBD;
import com.mycompany.evidenciacrudproyectomedicoweb.modelo.Paciente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    // Insertar un paciente
    public void insertar(Paciente paciente) {
        String sql = "INSERT INTO paciente (nombre, correo, fecha_nacimiento, sexo, etnia, pais) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.println("Conexión OK. Intentando insertar paciente...");

            ps.setString(1, paciente.getNombre());
            ps.setString(2, paciente.getCorreo());
            ps.setDate(3, paciente.getFechaNacimiento());
            ps.setString(4, paciente.getSexo());
            ps.setString(5, paciente.getEtnia());
            ps.setString(6, paciente.getPais());

            int filas = ps.executeUpdate();
            System.out.println("Filas insertadas: " + filas);

        } catch (SQLException e) {
            System.out.println("ERROR al insertar paciente: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Listar todos los pacientes
    public List<Paciente> listar() {
        List<Paciente> lista = new ArrayList<>();
        String sql = "SELECT * FROM paciente";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("Conexión OK. Consultando pacientes...");

            while (rs.next()) {
                Paciente paciente = new Paciente();
                paciente.setIdPaciente(rs.getInt("id_paciente"));
                paciente.setNombre(rs.getString("nombre"));
                paciente.setCorreo(rs.getString("correo"));
                paciente.setFechaNacimiento(rs.getDate("fecha_nacimiento"));
                paciente.setSexo(rs.getString("sexo"));
                paciente.setEtnia(rs.getString("etnia"));
                paciente.setPais(rs.getString("pais"));
                lista.add(paciente);
            }

            System.out.println("Pacientes encontrados: " + lista.size());

        } catch (SQLException e) {
            System.out.println("ERROR al listar pacientes:");
            e.printStackTrace();
        }

        return lista;
    }

    // Buscar paciente por ID
    public Paciente buscarPorId(int id) {
        String sql = "SELECT * FROM paciente WHERE id_paciente = ?";
        Paciente paciente = null;

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    paciente = new Paciente();
                    paciente.setIdPaciente(rs.getInt("id_paciente"));
                    paciente.setNombre(rs.getString("nombre"));
                    paciente.setCorreo(rs.getString("correo"));
                    paciente.setFechaNacimiento(rs.getDate("fecha_nacimiento"));
                    paciente.setSexo(rs.getString("sexo"));
                    paciente.setEtnia(rs.getString("etnia"));
                    paciente.setPais(rs.getString("pais"));
                }
            }

        } catch (SQLException e) {
            System.out.println("ERROR al buscar paciente:");
            e.printStackTrace();
        }

        return paciente;
    }

    // Actualizar paciente
    public void actualizar(Paciente paciente) {
        String sql = "UPDATE paciente SET nombre = ?, correo = ?, fecha_nacimiento = ?, sexo = ?, etnia = ?, pais = ? WHERE id_paciente = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, paciente.getNombre());
            ps.setString(2, paciente.getCorreo());
            ps.setDate(3, paciente.getFechaNacimiento());
            ps.setString(4, paciente.getSexo());
            ps.setString(5, paciente.getEtnia());
            ps.setString(6, paciente.getPais());
            ps.setInt(7, paciente.getIdPaciente());

            int filas = ps.executeUpdate();
            System.out.println("Filas actualizadas: " + filas);

        } catch (SQLException e) {
            System.out.println("ERROR al actualizar paciente:");
            e.printStackTrace();
        }
    }

    // Eliminar paciente
    public void eliminar(int id) {
        String sql = "DELETE FROM paciente WHERE id_paciente = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            System.out.println("Filas eliminadas: " + filas);

        } catch (SQLException e) {
            System.out.println("ERROR al eliminar paciente:");
            e.printStackTrace();
        }
    }
}