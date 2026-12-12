package dao;

import conexiones.conectorMysql;
import modelos.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    private conectorMysql mysql = new conectorMysql();

    public Usuario login(String usuario, String contrasena)
            throws SQLException {
        String sql = "SELECT id, usuario, perfil, estudiante_id " +
                "FROM usuarios WHERE usuario=? AND contrasena=SHA2(?,256)";
        try (Connection c = mysql.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, usuario);
            ps.setString(2, contrasena);
            try (ResultSet r = ps.executeQuery()) {
                if (r.next()) {
                    return new Usuario(r.getInt("id"),
                            r.getString("usuario"), r.getString("perfil"),
                            r.getInt("estudiante_id")
                    );
                }
            }
        }
        return null;
    }
}
