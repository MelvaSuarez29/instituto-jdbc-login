package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.conectorMysql;
import ec.edu.esfot.instituto.modelos.Estudiante;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDAO {

    public List<Estudiante> consultarEstudiantes() throws SQLException {
        List<Estudiante> lisEstudiantes = new ArrayList<>();
        String sql = "SELECT id, nombre, apellido, carrera, edad, promedio "
                + "FROM estudiantes ORDER BY id";

        try (Connection conexion = conectorMysql.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lisEstudiantes.add(buscar(rs));
            }
        }
        return lisEstudiantes;
    }

    public Estudiante buscarPorId(Integer id) throws SQLException {
        String sql = "SELECT id, nombre, apellido, carrera, edad, promedio "
                + "FROM estudiantes WHERE id = ?";

        try (Connection conexion = conectorMysql.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? buscar(rs) : null;
            }
        }
    }

    private Estudiante buscar(ResultSet rs) throws SQLException {
        Estudiante estudiante = new Estudiante();
        estudiante.setId(rs.getInt("id"));
        estudiante.setNombre(rs.getString("nombre"));
        estudiante.setApellido(rs.getString("apellido"));
        estudiante.setCarrera(rs.getString("carrera"));
        estudiante.setEdad(rs.getInt("edad"));
        estudiante.setPromedio(rs.getDouble("promedio"));
        return estudiante;
    }
}