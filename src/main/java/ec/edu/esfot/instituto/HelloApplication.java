package ec.edu.esfot.instituto;

import ec.edu.esfot.instituto.modelos.Usuario;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    private static Usuario usuarioActual;

    public static Usuario getUsuarioActual() {
        return usuarioActual;
    }
    public static void setUsuarioActual(Usuario usuarioActual) {
        HelloApplication.usuarioActual = usuarioActual;
    }

    public static void cerrarSesion(){
        usuarioActual = null;
    }

    public static boolean haySesion(){
        return usuarioActual != null;
    }

    public static boolean esProfesor(){
        return usuarioActual != null && "PROFESOR".equals(usuarioActual.getPerfil());
    }
    public static boolean esEstudiante(){
        return usuarioActual != null && "ESTUDIANTE".equals(usuarioActual.getPerfil());
    }

    public static void cambiarEscena(Node origen, String fxmlPath, String titulo, double ancho, double alto){
        try{
            FXMLLoader fxmlLoader = new FXMLLoader( HelloApplication.class.getResource(fxmlPath));
            Scene scene = new Scene(fxmlLoader.load(), ancho, alto);
            Stage stage = (Stage) origen.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle(titulo);
        } catch (IOException e) {
            System.err.println("Error cargando " + fxmlPath + ": " + e.getMessage());
            e.printStackTrace();
        }
    }
    public static void regresarLogin(Node origen ){
        try{
            FXMLLoader fxmlLoader = new FXMLLoader( HelloApplication.class.getResource("/ec/edu/esfot/instituto/login-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 518,422);
            Stage stage = (Stage) origen.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Sistema Académico MS - Inicio de Sesión");
            stage.show();
            stage.setResizable(false);
        }catch (IOException e){
            System.err.println("Error cargando " + origen.getScene().getWindow() + ": " + e.getMessage());
            e.printStackTrace();
        }
    }


    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ec/edu/esfot/instituto/login-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 518,422);
        Stage stage = (Stage) primaryStage;
        stage.setTitle("Sistema Académico MS - Inicio de Sesión");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
