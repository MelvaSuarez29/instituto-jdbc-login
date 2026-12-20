package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.HelloApplication;
import ec.edu.esfot.instituto.modelos.Usuario;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MenuEstudianteController {

    @FXML
    private Label lblusuario;
    @FXML
    private Label lblperfil;

    @FXML
    private void initialize() {
        if (!HelloApplication.esEstudiante()) {
            Platform.runLater(() -> HelloApplication.regresarLogin(lblusuario));
            return;
        }
        Usuario usuario = HelloApplication.getUsuarioActual();
        lblusuario.setText("Usuario:  " + usuario.getUsuario());
        lblperfil.setText("Perfil:    " + usuario.getPerfil());
    }

    @FXML
    public void consultarNotas() {
        if (!HelloApplication.esEstudiante()) {
            HelloApplication.regresarLogin(lblusuario);
            return;
        }
        HelloApplication.cambiarEscena(
                lblusuario,
                "/ec/edu/esfot/instituto/notas-view.fxml",
                "Calificaciones Registradas",
                694, 499
        );
    }

    @FXML
    public void cerrarSesion(ActionEvent actionEvent) {
        HelloApplication.cerrarSesion();
        HelloApplication.regresarLogin(lblusuario);
    }
}