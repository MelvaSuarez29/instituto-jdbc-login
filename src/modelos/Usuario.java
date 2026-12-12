package modelos;

public class Usuario {
    private int id, estudianteId;
    private String usuario, perfil;

    public Usuario(int id, int estudianteId, String usuario, String perfil) {
        this.id = id;
        this.estudianteId = estudianteId;
        this.usuario = usuario;
        this.perfil = perfil;
    }

    public int getId() {return id;}
    public int getEstudianteId() {return estudianteId;}
    public String getUsuario() {return usuario;}
    public String getPerfil() {return perfil;}
}
