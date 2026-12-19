package ec.edu.esfot.instituto.modelos;

public class Estudiante {
    private int id;
    private String nombre;
    private String apellido;
    private String carrera;
    private int edad;
    private double promedio;

    public Estudiante (){}

    public Estudiante(int id, String nombre, String apellido, String carrera, int edad, double promedio) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.carrera = carrera;
        this.edad = edad;
        this.promedio = promedio;
    }

    public int getId() {return id;}
    public String getNombre() {return nombre;}
    public String getApellido() {return apellido;}
    public String getCarrera() {return carrera;}
    public int getEdad() {return edad;}
    public double getPromedio() {return promedio;}

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    @Override
    public String toString() {
        return "Estudiante" +
                "id: " + id +
                ", nombre: " + nombre +
                ", apellido: " + apellido +
                ", carrera: " + carrera +
                ", edad: " + edad +
                ", promedio: " + promedio;
    }
}
