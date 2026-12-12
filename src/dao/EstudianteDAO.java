package dao;

import conexiones.conectorMysql;
import modelos.Estudiante;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

public class EstudianteDAO {

    private conectorMysql mysql = new conectorMysql();

    public List<Estudiante> consultarEstudiantes() throws SQLException {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, apellido, carrera, edad, promedio FROM estudiantes";

        try (Connection c = mysql.conectar();
             Statement st = c.createStatement();
             ResultSet r = st.executeQuery(sql)) {

            while (r.next()) {
                lista.add(new Estudiante(
                        r.getInt(1),
                        r.getString("nombre"),
                        r.getString("apellido"),
                        r.getString("carrera"),
                        r.getInt("edad"),
                        r.getDouble("promedio")
                ));
            }
        }
        return lista;
    }
}
