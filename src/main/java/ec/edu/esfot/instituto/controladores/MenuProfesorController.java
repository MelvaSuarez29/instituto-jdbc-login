package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.HelloApplication;
import ec.edu.esfot.instituto.modelos.Usuario;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MenuProfesorController {

    @FXML
    private Label lblusuario;
    @FXML
    private Label lblperfil;

    @FXML
    private void initialize() {
        if (!HelloApplication.esProfesor()) {
            Platform.runLater(() -> HelloApplication.regresarLogin(lblusuario));
            return;
        }
        Usuario usuario = HelloApplication.getUsuarioActual();
        lblusuario.setText("Usuario:  " + usuario.getUsuario());
        lblperfil.setText("Perfil:    " + usuario.getPerfil());
    }

    @FXML
    public void abrirEstudiantes() {
        if (!verificarProfesor()) return;
        HelloApplication.cambiarEscena(
                lblusuario,
                "/ec/edu/esfot/instituto/estudiantes-view.fxml",
                "Listado de Estudiantes",
                771, 527
        );
    }

    @FXML
    public void abrirAsignaturas() {
        if (!verificarProfesor()) return;
        HelloApplication.cambiarEscena(
                lblusuario,
                "/ec/edu/esfot/instituto/asignaturas-view.fxml",
                "Consultar Asignaturas",
                656, 499
        );
    }

    @FXML
    public void abrirRegistrarNota() {
        if (!verificarProfesor()) return;
        HelloApplication.cambiarEscena(
                lblusuario,
                "/ec/edu/esfot/instituto/registrar-nota-view.fxml",
                "Registrar Calificación",
                632, 522
        );
    }

    @FXML
    public void abrirNotas(ActionEvent actionEvent) {
        if (!verificarProfesor()) return;
        HelloApplication.cambiarEscena(
                lblusuario,
                "/ec/edu/esfot/instituto/notas-view.fxml",
                " Todas las Calificaciones",
                694, 499
        );
    }

    @FXML
    public void cerrarSesion(ActionEvent actionEvent) {
        HelloApplication.cerrarSesion();
        HelloApplication.regresarLogin(lblusuario);
    }

    private boolean verificarProfesor() {
        if (!HelloApplication.esProfesor()) {
            HelloApplication.regresarLogin(lblusuario);
            return false;
        }
        return true;
    }
}