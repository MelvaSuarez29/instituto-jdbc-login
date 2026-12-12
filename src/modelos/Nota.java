package modelos;

public class Nota {
    private int estudianteId, asignaturaId;
    private  double calificacion;

    public Nota(int estudianteId, int asignaturaId, double calificacion) {
        this.estudianteId = estudianteId;
        this.asignaturaId = asignaturaId;
        this.calificacion = calificacion;
    }

    public int getEstudianteId() {return estudianteId;}
    public int getAsignaturaId() {return asignaturaId;}
    public double getCalificacion() {return calificacion;}
}
