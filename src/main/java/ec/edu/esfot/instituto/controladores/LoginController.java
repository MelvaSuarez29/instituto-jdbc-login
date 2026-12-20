package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.HelloApplication;
import ec.edu.esfot.instituto.dao.UsuarioDAO;
import ec.edu.esfot.instituto.modelos.Usuario;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class LoginController {

    @FXML
    private TextField txtUsuario;
    @FXML
    private PasswordField txtContrasena;
    @FXML
    private Label lblMensaje;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @FXML
    private void ingresar() {
        String usuario = txtUsuario.getText() == null ? "" : txtUsuario.getText().trim();
        String contrasena = txtContrasena.getText() == null ? "" : txtContrasena.getText();

        if (usuario.isEmpty() || contrasena.isEmpty()) {
            mostrar("Ingrese usuario o contraseña en los campos correspondientes", true);
            return;
        }

        try {
            Usuario u = usuarioDAO.autenticar(usuario, contrasena);
            if (u == null) {
                mostrar("Las credenciales ingresadas son incorrectas", true);
                return;
            }

            HelloApplication.setUsuarioActual(u);

            if ("ESTUDIANTE".equals(u.getPerfil())) {
                HelloApplication.cambiarEscena(
                        txtUsuario,
                        "/ec/edu/esfot/instituto/estudiante-menu-view.fxml",
                        "Menú Estudiante",
                        502, 400
                );
            } else if ("PROFESOR".equals(u.getPerfil())) {
                HelloApplication.cambiarEscena(
                        txtUsuario,
                        "/ec/edu/esfot/instituto/profesor-menu-view.fxml",
                        "Menú Profesor",
                        540, 400
                );
            } else {
                HelloApplication.cerrarSesion();
                mostrar("El usuario ingresado no fue encontrado", true);
            }

        } catch (SQLException e) {
            mostrar("Error de conexión con MySQL: " + e.getMessage(), true);
        }
    }

    @FXML
    private void limpiar() {
        txtUsuario.clear();
        txtContrasena.clear();
        lblMensaje.setText("");
    }

    private void mostrar(String mensaje, boolean error) {
        lblMensaje.setText(mensaje);
        lblMensaje.setStyle(error
                ? "-fx-text-fill: #c0392b;"
                : "-fx-text-fill: #27ae60;");
    }
}