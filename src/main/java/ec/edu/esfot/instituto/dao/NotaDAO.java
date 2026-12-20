package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.conectorMysql;
import ec.edu.esfot.instituto.modelos.Nota;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NotaDAO {

    public int registrar(Nota n) throws SQLException {
        String sql = "INSERT INTO notas (estudiante_id, asignatura_id, profesor_id, calificacion) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conexion = conectorMysql.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, n.getEstudianteId());
            ps.setInt(2, n.getAsignaturaId());
            ps.setInt(3, n.getProfesorId());
            ps.setDouble(4, n.getCalificacion());
            return ps.executeUpdate();
        }
    }

    public boolean existeNota(int estudianteId, int asignaturaId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM notas "
                + "WHERE estudiante_id = ? AND asignatura_id = ?";

        try (Connection conexion = conectorMysql.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, estudianteId);
            ps.setInt(2, asignaturaId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    public List<Nota> consultarPorEstudiante(int estudianteId) throws SQLException {
        List<Nota> notas = new ArrayList<>();
        String sql = "SELECT n.id, n.estudiante_id, n.asignatura_id, "
                + "n.profesor_id, n.calificacion, a.nombre AS asignatura_nombre "
                + "FROM notas n "
                + "JOIN asignaturas a ON n.asignatura_id = a.id "
                + "WHERE n.estudiante_id = ? "
                + "ORDER BY a.nombre";

        try (Connection conexion = conectorMysql.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, estudianteId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Nota nota = new Nota();
                    nota.setId(rs.getInt("id"));
                    nota.setEstudianteId(rs.getInt("estudiante_id"));
                    nota.setAsignaturaId(rs.getInt("asignatura_id"));
                    nota.setProfesorId(rs.getInt("profesor_id"));
                    nota.setCalificacion(rs.getDouble("calificacion"));
                    nota.setAsignaturaNombre(rs.getString("asignatura_nombre"));
                    notas.add(nota);
                }
            }
        }
        return notas;
    }

    public List<Nota> consultarTodas() throws SQLException {
        List<Nota> notas = new ArrayList<>();
        String sql = "SELECT n.id, n.estudiante_id, n.asignatura_id, "
                + "n.profesor_id, n.calificacion, "
                + "CONCAT(e.nombre, ' ', e.apellido) AS estudiante_nombre, "
                + "a.nombre AS asignatura_nombre "
                + "FROM notas n "
                + "JOIN estudiantes e ON n.estudiante_id = e.id "
                + "JOIN asignaturas a ON n.asignatura_id = a.id "
                + "ORDER BY e.apellido, e.nombre, a.nombre";

        try (Connection conexion = conectorMysql.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Nota nota = new Nota();
                nota.setId(rs.getInt("id"));
                nota.setEstudianteId(rs.getInt("estudiante_id"));
                nota.setAsignaturaId(rs.getInt("asignatura_id"));
                nota.setProfesorId(rs.getInt("profesor_id"));
                nota.setCalificacion(rs.getDouble("calificacion"));
                nota.setEstudianteNombre(rs.getString("estudiante_nombre"));
                nota.setAsignaturaNombre(rs.getString("asignatura_nombre"));
                notas.add(nota);
            }
        }
        return notas;
    }
}