package uniquindio.edu.co.gimnasiouq.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import uniquindio.edu.co.gimnasiouq.factory.ModelFactory;
import uniquindio.edu.co.gimnasiouq.model.*;

public class LoginController {

    @FXML
    private TextField txtIdentificacion;

    @FXML
    private PasswordField txtContrasena;

    @FXML
    private Button btnIngresar;

    private Gimnasio gimnasio = ModelFactory.getInstance().getGimnasio();

    @FXML
    private void handleLogin() {
        String identificacion = txtIdentificacion.getText();
        String contrasena = txtContrasena.getText();

        Usuario usuario = gimnasio.login(identificacion, contrasena);

        if (identificacion.equals("1005") && contrasena.equals("1005")) {
            abrirVistaRecepcionista();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("Bienvenido");
            alert.setContentText("Acceso exitoso para Recepcionista");
            alert.showAndWait();
        } else if (identificacion.equals("2001") && contrasena.equals("2001")) {
            abrirVistaModerador();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("Bienvenido");
            alert.setContentText("Acceso exitoso para Moderador");
            alert.showAndWait();
        } else if (usuario != null) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("Bienvenido");
            alert.setContentText("Acceso exitoso para: " + usuario.getNombre());
            alert.showAndWait();

            // Aquí puedes agregar lógica para otros tipos de usuario si quieres

        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("Error de autenticación");
            alert.setContentText("Identificación o contraseña incorrecta");
            alert.showAndWait();
        }
    }

    private void abrirVistaModerador() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/uniquindio/edu/co/gimnasiouq/view/moderador-view.fxml"));
            Parent root = loader.load();

            // Pasar la misma instancia del gimnasio
            ModeradorController moderadorController = loader.getController();


            // Obtener la ventana actual y reemplazar la escena
            Stage stage = (Stage) btnIngresar.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Panel del Moderador - Gimnasio UQ");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("Error al cargar la vista");
            alert.setContentText("No se pudo abrir la interfaz del moderador.");
            alert.showAndWait();
        }
    }


    private void abrirVistaRecepcionista() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/uniquindio/edu/co/gimnasiouq/view/recepcionista-view.fxml"));
            Parent root = loader.load();

            // Pasar la misma instancia del gimnasio
            RecepcionistaController recepcionistaController = loader.getController();

            // Obtener la ventana actual y reemplazar la escena
            Stage stage = (Stage) btnIngresar.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Panel del Recepcionista - Gimnasio UQ");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("Error al cargar la vista");
            alert.setContentText("No se pudo abrir la interfaz del recepcionista.");
            alert.showAndWait();
        }
    }
}
