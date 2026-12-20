package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.HelloApplication;
import ec.edu.esfot.instituto.dao.NotaDAO;
import ec.edu.esfot.instituto.modelos.Nota;
import ec.edu.esfot.instituto.modelos.Usuario;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.util.List;

public class NotasController {

    @FXML private Label lblTitulo;
    @FXML private TableView<Nota> tabla;
    @FXML private TableColumn<Nota, String> colEstudiante;
    @FXML private TableColumn<Nota, String> colAsignatura;
    @FXML private TableColumn<Nota, Double> colCalificacion;
    @FXML private Label lblMensaje;

    private final NotaDAO dao = new NotaDAO();

    @FXML
    private void initialize() {
        if (!HelloApplication.haySesion()) {
            Platform.runLater(() -> HelloApplication.regresarLogin(tabla));
            return;
        }

        colEstudiante.setCellValueFactory(new PropertyValueFactory<>("estudianteNombre"));
        colAsignatura.setCellValueFactory(new PropertyValueFactory<>("asignaturaNombre"));
        colCalificacion.setCellValueFactory(new PropertyValueFactory<>("calificacion"));

        try {
            if (HelloApplication.esEstudiante()) {
                Usuario u = HelloApplication.getUsuarioActual();
                if (u.getEstudianteId() == null) {
                    lblMensaje.setText("Usuario ESTUDIANTE sin estudiante vinculado");
                    return;
                }
                lblTitulo.setText("Mis Calificaciones");
                colEstudiante.setVisible(false);
                List<Nota> lista = dao.consultarPorEstudiante(u.getEstudianteId());
                tabla.setItems(FXCollections.observableArrayList(lista));
                lblMensaje.setText("Total: " + lista.size() + " calificaciones");

            } else if (HelloApplication.esProfesor()) {
                lblTitulo.setText("Consulta de calificaciones");
                colEstudiante.setVisible(true);
                List<Nota> lista = dao.consultarTodas();
                tabla.setItems(FXCollections.observableArrayList(lista));
                lblMensaje.setText("Total: " + lista.size() + " calificaciones");

            } else {
                Platform.runLater(() -> HelloApplication.regresarLogin(tabla));
            }
        } catch (SQLException e) {
            lblMensaje.setText("Error al consultar calificaciones: " + e.getMessage());
        }
    }

    @FXML
    private void volver() {
        if (!HelloApplication.haySesion()) {
            HelloApplication.regresarLogin(tabla);
            return;
        }
        if (HelloApplication.esEstudiante()) {
            HelloApplication.cambiarEscena(tabla,
                    "/ec/edu/esfot/instituto/estudiante-menu-view.fxml",
                    "Menú Estudiante", 502, 400);
        } else {
            HelloApplication.cambiarEscena(tabla,
                    "/ec/edu/esfot/instituto/profesor-menu-view.fxml",
                    "Menú Profesor", 540, 400);
        }
    }
}