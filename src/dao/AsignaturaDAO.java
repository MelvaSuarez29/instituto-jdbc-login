package dao;

import conexiones.conectorMysql;
import modelos.Asignatura;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

public class AsignaturaDAO {

    private conectorMysql mysql = new conectorMysql();

    public List<Asignatura> consultarAsignaturas() throws SQLException {
        List<Asignatura> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, creditos FROM asignaturas";

        try (Connection c = mysql.conectar();
             Statement st = c.createStatement();
             ResultSet r = st.executeQuery(sql)) {

            while (r.next()) {
                lista.add(new Asignatura(
                        r.getInt("id"),
                        r.getString("nombre"),
                        r.getInt("creditos")
                ));
            }
        }
        return lista;
    }
}
