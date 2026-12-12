package dao;

import conexiones.conectorMysql;
import modelos.Nota;
import modelos.Usuario;

import java.sql.*;

public class NotaDAO {

    private conectorMysql mysql = new conectorMysql();

    public void insertarNota(Nota nota, Usuario usuario) throws SQLException {
        if(!"PROFESOR".equals(usuario.getPerfil())){
            System.out.println("Acceso denegado");
            return;
        }
        double valor = nota.getCalificacion();
        if(!(valor >= 0 && valor <= 10)){
            System.out.println("Calificación incorrecta");
            return;
        }
        String sql = "INSERT INTO notas(estudiante_id, asignatura_id, profesor_id, calificacion) VALUES(?,?,?,?)";
        try(Connection c = mysql.conectar();
            PreparedStatement ps = c.prepareStatement(sql)){
            ps.setInt(1, nota.getEstudianteId());
            ps.setInt(2, nota.getAsignaturaId());
            ps.setInt(3, usuario.getId());
            ps.setDouble(4, valor);
            System.out.println("Notas registradas: "+ps.executeUpdate());
        }
    }

    public void consultarMisNotas(Usuario usuario) throws SQLException{
        if(!"ESTUDIANTE".equals(usuario.getPerfil())){
            System.out.println("Acceso denegado");
            return;
        }
        String sql = "SELECT a.nombre AS asignatura, n.calificacion " +
                "FROM notas n JOIN asignaturas a ON n.asignatura_id = a.id " +
                "WHERE n.estudiante_id = ?";

        try(Connection c = mysql.conectar();
            PreparedStatement ps = c.prepareStatement(sql)){
            ps.setInt(1, usuario.getEstudianteId());
            try(ResultSet r = ps.executeQuery()){
                while(r.next()){
                    System.out.println(r.getString("asignatura") +
                            " | " + r.getDouble("calificacion"));
                }
            }
        }
    }

    public void consultarTodasNotas(Usuario usuario) throws SQLException{
        if(!"PROFESOR".equals(usuario.getPerfil())){
            System.out.println("Acceso denegado");
            return;
        }
        String sql = "SELECT e.nombre, e.apellido, " +
                "a.nombre AS asignatura, n.calificacion FROM notas n " +
                "JOIN estudiantes e ON n.estudiante_id = e.id " +
                "JOIN asignaturas a ON n.asignatura_id = a.id";

        try(Connection c = mysql.conectar();
            Statement st = c.createStatement();
            ResultSet r = st.executeQuery(sql)){
            while(r.next()){
                System.out.println(r.getString("nombre") + " " +
                        r.getString("apellido") + " | " +
                        r.getString("asignatura") + " | " +
                        r.getDouble("calificacion"));
            }
        }
    }
}
