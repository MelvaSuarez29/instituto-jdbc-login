package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.HelloApplication;
import ec.edu.esfot.instituto.dao.EstudianteDAO;
import ec.edu.esfot.instituto.modelos.Estudiante;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.util.List;

public class EstudiantesController {

    @FXML
    private TableView<Estudiante> tabla;
    @FXML
    private TableColumn<Estudiante,Integer> colId;
    @FXML
    private TableColumn<Estudiante,String> colNombre;
    @FXML
    private TableColumn<Estudiante,String> colApellido;
    @FXML
    private TableColumn<Estudiante,String> colCarrera;
    @FXML
    private TableColumn<Estudiante,Integer> colEdad;
    @FXML
    private TableColumn<Estudiante,Double> colPromedio;
    @FXML
    private Label lblMensaje;

    private final EstudianteDAO estudianteDAO = new EstudianteDAO();

    @FXML
    private void initialize() {
      if(!HelloApplication.esProfesor()){
          Platform.runLater(()->{
              HelloApplication.regresarLogin(tabla);
          });
          return;
      }
      colId.setCellValueFactory(new PropertyValueFactory<>("id"));
      colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
      colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));
      colCarrera.setCellValueFactory(new PropertyValueFactory<>("carrera"));
      colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));
      colPromedio.setCellValueFactory(new PropertyValueFactory<>("promedio"));

      try{
          List<Estudiante> estudiantes = estudianteDAO.consultarEstudiantes();
          tabla.setItems(FXCollections.observableArrayList(estudiantes));
          lblMensaje.setText("Total: " + estudiantes.size() + " estudiantes");
      }catch(SQLException e){
          lblMensaje.setText("Error consultando estudiantes");
      }
    }
    public void volver(ActionEvent actionEvent) {
        if(!HelloApplication.esProfesor()){
            HelloApplication.regresarLogin(tabla);
            return;
        }
        HelloApplication.cambiarEscena(
                tabla,
                "/ec/edu/esfot/instituto/profesor-menu-view.fxml",
                "Menú Profesor",
                540,400
        );
    }
}
