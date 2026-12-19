package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.conectorMysql;
import ec.edu.esfot.instituto.modelos.Asignatura;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AsignaturaDAO {

    public List<Asignatura> consultarAsignaturas() throws SQLException {
        List<Asignatura> lisAsignaturas = new ArrayList<>();
        String sql = "SELECT id, nombre, creditos FROM asignaturas ORDER BY id";

        try(Connection conexion = conectorMysql.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();){

            while(rs.next()){
                lisAsignaturas.add(buscar(rs));
            }
        }
        return lisAsignaturas;
    }

    public Asignatura buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nombre, creditos FROM asignaturas WHERE id = ?";

        try(Connection conexion = conectorMysql.conectar();
        PreparedStatement ps = conexion.prepareStatement(sql);){
            ps.setInt(1, id);

            try(ResultSet rs = ps.executeQuery()){
                return rs.next() ? buscar(rs) : null;
            }
        }
    }

    public Asignatura buscar(ResultSet rs) throws SQLException {
        Asignatura asignatura = new Asignatura();
        asignatura.setId(rs.getInt("id"));
        asignatura.setNombre(rs.getString("nombre"));
        asignatura.setCreditos(rs.getInt("creditos"));
        return asignatura;
    }
}
