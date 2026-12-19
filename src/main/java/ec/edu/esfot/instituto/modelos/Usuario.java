package ec.edu.esfot.instituto.modelos;

public class Usuario {
    private int id;
    private String usuario;
    private String contrasena;
    private String perfil;
    private Integer estudianteId;

    public Usuario() {}

    public Usuario(int id, String usuario, String contrasena, String perfil, Integer estudianteId) {
        this.id = id;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.perfil = perfil;
        this.estudianteId = estudianteId;
    }

    public int getId() {return id;}
    public String getUsuario() {return usuario;}
    public String getContrasena() {return contrasena;}
    public String getPerfil() {return perfil;}
    public Integer getEstudianteId() {return estudianteId;}

    public void setId(int id) {
        this.id = id;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public void setPerfil(String perfil) {
        this.perfil = perfil;
    }

    public void setEstudianteId(Integer estudianteId) {
        this.estudianteId = estudianteId;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", usuario='" + usuario + '\'' +
                ", contrasena='" + contrasena + '\'' +
                ", perfil='" + perfil + '\'' +
                ", estudianteId=" + estudianteId;
    }
}
