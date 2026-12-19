package ec.edu.esfot.instituto.modelos;

public class Nota {
    private int id;
    private int estudianteId;
    private int asignaturaId;
    private int profesorId;
    private double calificacion;

    private String estudianteNombre;
    private String asignaturaNombre;

    public Nota(){}
    public Nota(int id, int estudianteId, int asignaturaId, int profesorId, double calificacion) {
        this.id = id;
        this.estudianteId = estudianteId;
        this.asignaturaId = asignaturaId;
        this.profesorId = profesorId;
        this.calificacion = calificacion;
    }

    public int getId() {return id;}
    public int getEstudianteId() {return estudianteId;}
    public int getAsignaturaId() {return asignaturaId;}
    public int getProfesorId() {return profesorId;}
    public double getCalificacion() {return calificacion;}
    public String getEstudianteNombre() {return estudianteNombre;}
    public String getAsignaturaNombre() {return asignaturaNombre;}

    public void setId(int id) {
        this.id = id;
    }

    public void setEstudianteId(int estudianteId) {
        this.estudianteId = estudianteId;
    }

    public void setAsignaturaId(int asignaturaId) {
        this.asignaturaId = asignaturaId;
    }

    public void setProfesorId(int profesorId) {
        this.profesorId = profesorId;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }

    public void setEstudianteNombre(String estudianteNombre) {
        this.estudianteNombre = estudianteNombre;
    }

    public void setAsignaturaNombre(String asignaturaNombre) {
        this.asignaturaNombre = asignaturaNombre;
    }

    @Override
    public String toString() {
        return "Nota" +
                "id: " + id +
                ", estudianteId: " + estudianteId +
                ", asignaturaId: " + asignaturaId +
                ", profesorId: " + profesorId +
                ", calificacion=" + calificacion;
    }
}
