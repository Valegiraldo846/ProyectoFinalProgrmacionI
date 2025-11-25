package uniquindio.edu.co.gimnasiouq.application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import uniquindio.edu.co.gimnasiouq.controller.LoginController;
import uniquindio.edu.co.gimnasiouq.model.Gimnasio;

public class GimnasioUQApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/uniquindio/edu/co/gimnasiouq/view/login.fxml"));
        Parent root = loader.load();

        // Obtener el controlador asociado al FXML
        LoginController controller = loader.getController();

        // Configurar y mostrar la ventana principal
        Scene scene = new Scene(root);
        primaryStage.setTitle("Gimnasio UQ - Login");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args); // Llama al método start()
    }
}
