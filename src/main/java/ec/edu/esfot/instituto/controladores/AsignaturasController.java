package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.HelloApplication;
import ec.edu.esfot.instituto.dao.AsignaturaDAO;
import ec.edu.esfot.instituto.modelos.Asignatura;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.util.List;

public class AsignaturasController {

    @FXML private TableView<Asignatura> tabla;
    @FXML private TableColumn<Asignatura, Integer> colId;
    @FXML private TableColumn<Asignatura, String> colNombre;
    @FXML private TableColumn<Asignatura, Integer> colCreditos;
    @FXML private Label lblMensaje;

    private final AsignaturaDAO dao = new AsignaturaDAO();

    @FXML
    private void initialize() {
        if (!HelloApplication.esProfesor()) {
            Platform.runLater(() -> HelloApplication.regresarLogin(tabla));
            return;
        }

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCreditos.setCellValueFactory(new PropertyValueFactory<>("creditos"));

        try {
            List<Asignatura> lista = dao.consultarAsignaturas();
            tabla.setItems(FXCollections.observableArrayList(lista));
            lblMensaje.setText("Total: " + lista.size() + " asignaturas");
        } catch (SQLException e) {
            lblMensaje.setText("Error al consultar asignaturas: " + e.getMessage());
        }
    }

    @FXML
    private void volver() {
        if (!HelloApplication.esProfesor()) {
            HelloApplication.regresarLogin(tabla);
            return;
        }
        HelloApplication.cambiarEscena(tabla,
                "/ec/edu/esfot/instituto/profesor-menu-view.fxml",
                "Menú Profesor", 540, 400);
    }
}