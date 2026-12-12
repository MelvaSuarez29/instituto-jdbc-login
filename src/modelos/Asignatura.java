package modelos;

public class Asignatura {
    private int id;
    private String nombre;
    private int credito;

    public Asignatura(int id, String nombre, int credito) {
        this.id = id;
        this.nombre = nombre;
        this.credito = credito;
    }

    public int getId() {return id;}
    public String getNombre() {return nombre;}
    public int getCredito() {return credito;}

}
