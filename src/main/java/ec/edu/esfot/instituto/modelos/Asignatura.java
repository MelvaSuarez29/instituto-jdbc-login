package ec.edu.esfot.instituto.modelos;

public class Asignatura {
    private int id;
    private String nombre;
    private int creditos;

    public Asignatura() {}

    public Asignatura(int id, String nombre, int creditos) {
        this.id = id;
        this.nombre = nombre;
        this.creditos = creditos;
    }

    public int getId() {return id;}
    public String getNombre() {return nombre;}
    public int getCreditos() {return creditos;}

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    @Override
    public String toString() {
        return "Asignatura " +
                "id: " + id +
                ", nombre: '" + nombre  +
                ", creditos: " + creditos;
    }
}
