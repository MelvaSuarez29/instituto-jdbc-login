import dao.*;
import modelos.*;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        UsuarioDAO usuarios = new UsuarioDAO();

        while(true){
            System.out.println("============= SISTEMA ACADÉMICO INSTITUTO =========");
            System.out.println("\n------------------- INSTITUTO -------------------");
            System.out.println("1. Iniciar sesión | 2. Salir");
            System.out.print("Opción: ");
            String opcion = teclado.nextLine();
            if(opcion.equals("2")){
                System.out.println("Saliendo del sistema "); break;
            }
            if(!opcion.equals("1")){
                System.out.println("La opcion ingresada no es válida. Intente nuevamente"); continue;
            }
            System.out.print("Usuario: ");
            String nombre = teclado.nextLine();
            System.out.print("Contraseña: ");
            String clave = teclado.nextLine();

            try {
                Usuario actual = usuarios.login(nombre, clave);
                if(actual == null){
                    System.out.println("Credenciales incorrectas. Verifica los datos ingresados");
                }else if(actual.getPerfil().equals("ESTUDIANTE")){
                    menuEstudiante(teclado, actual);
                }else if(actual.getPerfil().equals("PROFESOR")){
                    menuProfesor(teclado, actual);
                }else{
                    System.out.println("Perfil desconocido");
                }
            } catch (SQLException e) {
                System.out.println("Error de base de datos: "+e.getMessage());
            }
        }
        teclado.close();
    }

    public static void menuEstudiante(Scanner t, Usuario u) {
        NotaDAO notas = new NotaDAO();
        while (true) {
            System.out.println("\nESTUDIANTE: " + u.getUsuario());
            System.out.println("1. Mis notas | 2. Cerrar sesión");
            System.out.print("Opcion: ");
            String op = t.nextLine();

            if (op.equals("2")) {
                return;
            }
            try {
                if (op.equals("1")) {
                    notas.consultarMisNotas(u);
                } else {
                    System.out.println("Opcion incorrecta");
                }
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void menuProfesor(Scanner t, Usuario u) {
        NotaDAO notas = new NotaDAO();
        EstudianteDAO estDAO = new EstudianteDAO();
        AsignaturaDAO asigDAO = new AsignaturaDAO();

        while (true) {
            System.out.println("\nPROFESOR: " + u.getUsuario());
            System.out.println("1. Estudiantes    |  2. Asignaturas");
            System.out.println("3. Registrar nota |  4. Ver notas    | 5. Salir");
            System.out.print("Opción: ");
            String op = t.nextLine();

            try {
                if (op.equals("1")) {
                    System.out.println("\n--- LISTA DE ESTUDIANTES ---");
                    List<Estudiante> listaEstudiantes = estDAO.consultarEstudiantes();
                    for (Estudiante est : listaEstudiantes) {
                        System.out.println("ID: " + est.getId() + " | " +
                                est.getNombre() + " " + est.getApellido() +
                                " | Carrera: " + est.getCarrera() +
                                " | Promedio: " + est.getPromedio());
                    }

                } else if (op.equals("2")) {
                    System.out.println("\n--- LISTA DE ASIGNATURAS ---");
                    List<Asignatura> listaAsignaturas = asigDAO.consultarAsignaturas();
                    for (Asignatura asig : listaAsignaturas) {
                        System.out.println("ID: " + asig.getId() + " | " +
                                asig.getNombre() + " | Creditos: " + asig.getCredito());
                    }

                } else if (op.equals("3")) {
                    System.out.println("\n--- REGISTRAR NOTA ---");
                    System.out.print("ID del Estudiante: ");
                    int idEst = Integer.parseInt(t.nextLine());
                    System.out.print("ID de la Asignatura: ");
                    int idAsig = Integer.parseInt(t.nextLine());
                    System.out.print("Calificación (0-10): ");
                    double calif = Double.parseDouble(t.nextLine());

                    Nota nuevaNota = new Nota(idEst, idAsig, calif);
                    notas.insertarNota(nuevaNota, u);

                } else if (op.equals("4")) {
                    System.out.println("\n--- TODAS LAS NOTAS ---");
                    notas.consultarTodasNotas(u);

                } else if (op.equals("5")) {
                    return;
                } else {
                    System.out.println("Opción incorrecta");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debes ingresar un número válido.");
            } catch (SQLException e) {
                System.out.println("Error SQL: " + e.getMessage());
            }
        }
    }
}