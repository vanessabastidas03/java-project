package com.ucc.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ucc.connection.DatabaseConnection;
import com.ucc.model.Estudiante;

public class EstudianteRepository implements IRepository<Estudiante> {

    private Connection obtenerConexion() throws SQLException {
        return DatabaseConnection.getInstanceConnection();
    }

    @Override
    public List<Estudiante> listarTodos() throws SQLException {
        List<Estudiante> estudiantes = new ArrayList<>();
        String sql = "SELECT * FROM estudiantes";
        
        try (Statement stmt = obtenerConexion().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Estudiante estudiante = new Estudiante();
                estudiante.setId(rs.getInt("id"));
                estudiante.setNombre(rs.getString("nombre"));
                estudiante.setApellido(rs.getString("apellido"));
                estudiante.setCorreo(rs.getString("correo"));
                estudiante.setEdad(rs.getInt("edad"));
                estudiantes.add(estudiante);
            }
        }
        return estudiantes;
    }

    @Override
    public Optional<Estudiante> buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM estudiantes WHERE id = ?";
        try (PreparedStatement ps = obtenerConexion().prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Estudiante estudiante = new Estudiante();
                    estudiante.setId(rs.getInt("id"));
                    estudiante.setNombre(rs.getString("nombre"));
                    estudiante.setApellido(rs.getString("apellido"));
                    estudiante.setCorreo(rs.getString("correo"));
                    estudiante.setEdad(rs.getInt("edad"));
                    return Optional.of(estudiante);
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public Estudiante guardar(Estudiante estudiante) throws SQLException {
        String sql = "INSERT INTO estudiantes(nombre, apellido, correo, edad) VALUES (?,?,?,?)";
        try (PreparedStatement ps = obtenerConexion().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, estudiante.getNombre());
            ps.setString(2, estudiante.getApellido());
            ps.setString(3, estudiante.getCorreo());
            ps.setInt(4, estudiante.getEdad());
            ps.executeUpdate();
            
            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    estudiante.setId(generatedKeys.getInt(1));
                }
            }
        }
        return estudiante;
    }

    @Override
    public Estudiante actualizar(Estudiante estudiante) throws SQLException {
        String sql = "UPDATE estudiantes SET nombre = ?, apellido = ?, correo = ?, edad = ? WHERE id = ?";
        try (PreparedStatement ps = obtenerConexion().prepareStatement(sql)) {
            ps.setString(1, estudiante.getNombre());
            ps.setString(2, estudiante.getApellido());
            ps.setString(3, estudiante.getCorreo());
            ps.setInt(4, estudiante.getEdad());
            ps.setInt(5, estudiante.getId());
            ps.executeUpdate();
        }
        return estudiante;
    }

    @Override
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM estudiantes WHERE id = ?";
        try (PreparedStatement ps = obtenerConexion().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}