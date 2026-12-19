package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.conectorMysql;
import ec.edu.esfot.instituto.modelos.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    public Usuario autenticar(String usuario, String contrasena) throws SQLException{
        String sql = "SELECT id, usuario, contrasena, perfil, estudiante_id FROM usuarios WHERE usuario = ? AND contrasena = SHA2(?, 256)";
        try (Connection conexion = conectorMysql.conectar();
        PreparedStatement ps = conexion.prepareStatement(sql)){
            ps.setString(1, usuario);
            ps.setString(2, contrasena);

            try (ResultSet rs = ps.executeQuery()){
                return rs.next() ? buscar(rs) : null;
            }
        }
    }
    public Usuario buscarPorId(int id) throws SQLException{
        String sql = "SELECT id, usuario, contrasena, perfil, estudiante_id FROM usuarios WHERE id = ?";

        try (Connection conexion = conectorMysql.conectar();
        PreparedStatement ps = conexion.prepareStatement(sql)){
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()){
                return rs.next() ? buscar(rs) : null;
            }
        }
    }
    public boolean esProfesor(int usuarioId) throws SQLException{
        String sql = "SELECT COUNT(*) FROM usuarios WHERE id = ? AND perfil= 'PROFESOR'";

        try(Connection conexion = conectorMysql.conectar();
        PreparedStatement ps = conexion.prepareStatement(sql)){
            ps.setInt(1, usuarioId);

            try (ResultSet rs = ps.executeQuery()){
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }
    public Usuario buscar(ResultSet rs) throws SQLException{
        Usuario usuario = new Usuario();
        usuario.setId(rs.getInt("id"));
        usuario.setUsuario(rs.getString("usuario"));
        usuario.setContrasena(rs.getString("contrasena"));
        usuario.setPerfil(rs.getString("perfil"));

        int estudianteId = rs.getInt("estudiante_id");
        usuario.setEstudianteId(rs.wasNull() ? null : estudianteId);
        return usuario;
    }
}
