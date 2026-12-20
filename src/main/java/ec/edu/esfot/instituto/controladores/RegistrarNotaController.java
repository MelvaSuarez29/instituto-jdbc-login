package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.HelloApplication;
import ec.edu.esfot.instituto.dao.AsignaturaDAO;
import ec.edu.esfot.instituto.dao.EstudianteDAO;
import ec.edu.esfot.instituto.dao.NotaDAO;
import ec.edu.esfot.instituto.dao.UsuarioDAO;
import ec.edu.esfot.instituto.modelos.Asignatura;
import ec.edu.esfot.instituto.modelos.Estudiante;
import ec.edu.esfot.instituto.modelos.Nota;
import ec.edu.esfot.instituto.modelos.Usuario;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class RegistrarNotaController {

    @FXML private ComboBox<Estudiante> cbEstudiante;
    @FXML private ComboBox<Asignatura> cbAsignatura;
    @FXML private TextField txtCalificacion;
    @FXML private Label lblMensaje;

    private final EstudianteDAO estudianteDAO = new EstudianteDAO();
    private final AsignaturaDAO asignaturaDAO = new AsignaturaDAO();
    private final NotaDAO notaDAO = new NotaDAO();
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @FXML
    private void initialize() {
        if (!HelloApplication.esProfesor()) {
            Platform.runLater(() -> HelloApplication.regresarLogin(cbEstudiante));
            return;
        }
        try {
            cbEstudiante.setItems(FXCollections.observableArrayList(
                    estudianteDAO.consultarEstudiantes()));
            cbAsignatura.setItems(FXCollections.observableArrayList(
                    asignaturaDAO.consultarAsignaturas()));
        } catch (SQLException e) {
            mostrar("Error al cargar datos: " + e.getMessage(), true);
        }
    }

    @FXML
    private void registrar() {
        if (!HelloApplication.esProfesor()) {
            mostrar("Acceso denegado: se requiere perfil PROFESOR", true);
            return;
        }

        Usuario profesor = HelloApplication.getUsuarioActual();
        if (profesor == null || profesor.getId() <= 0) {
            mostrar("Sesión inválida. Vuelva a iniciar sesión.", true);
            return;
        }

        Estudiante est = cbEstudiante.getValue();
        if (est == null) {
            mostrar("Seleccione un estudiante", true);
            return;
        }

        Asignatura asig = cbAsignatura.getValue();
        if (asig == null) {
            mostrar("Seleccione una asignatura", true);
            return;
        }

        String texto = txtCalificacion.getText() == null
                ? "" : txtCalificacion.getText().trim();
        if (texto.isEmpty()) {
            mostrar("Ingrese la calificación", true);
            return;
        }

        double calificacion;
        try {
            calificacion = Double.parseDouble(texto);
        } catch (NumberFormatException e) {
            mostrar("La calificación debe ser un número válido (use punto decimal)", true);
            return;
        }

        if (!Double.isFinite(calificacion) || calificacion < 0 || calificacion > 10) {
            mostrar("La calificación debe estar entre 0 y 10", true);
            return;
        }

        try {
            if (!usuarioDAO.esProfesor(profesor.getId())) {
                mostrar("Acceso denegado: el usuario no es PROFESOR en BD", true);
                return;
            }

            if (notaDAO.existeNota(est.getId(), asig.getId())) {
                mostrar("Ya existe una calificación para ese estudiante y asignatura", true);
                return;
            }

            Nota n = new Nota();
            n.setEstudianteId(est.getId());
            n.setAsignaturaId(asig.getId());
            n.setProfesorId(profesor.getId());
            n.setCalificacion(calificacion);

            int filas = notaDAO.registrar(n);
            if (filas > 0) {
                mostrar("Calificación registrada correctamente", false);
                limpiarCampos();
            } else {
                mostrar("No se pudo registrar la calificación", true);
            }

        } catch (SQLException e) {
            mostrar("Error al registrar en MySQL: " + e.getMessage(), true);
        }
    }

    @FXML
    private void limpiar() {
        limpiarCampos();
        lblMensaje.setText("");
    }

    private void limpiarCampos() {
        cbEstudiante.setValue(null);
        cbAsignatura.setValue(null);
        txtCalificacion.clear();
    }

    @FXML
    private void volver() {
        if (!HelloApplication.esProfesor()) {
            HelloApplication.regresarLogin(cbEstudiante);
            return;
        }
        HelloApplication.cambiarEscena(cbEstudiante,
                "/ec/edu/esfot/instituto/profesor-menu-view.fxml",
                "Menú Profesor", 540, 400);
    }

    private void mostrar(String mensaje, boolean error) {
        lblMensaje.setText(mensaje);
        lblMensaje.setStyle(error
                ? "-fx-text-fill: #c0392b;"
                : "-fx-text-fill: #27ae60;");
    }
}