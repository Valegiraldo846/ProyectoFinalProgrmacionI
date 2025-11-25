package uniquindio.edu.co.gimnasiouq.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;
import uniquindio.edu.co.gimnasiouq.factory.ModelFactory;
import uniquindio.edu.co.gimnasiouq.model.Clase;
import uniquindio.edu.co.gimnasiouq.model.Gimnasio;
import uniquindio.edu.co.gimnasiouq.model.Usuario;

import java.net.URL;
import java.util.ResourceBundle;

public class SeleccionarUsuarioController implements Initializable {

    @FXML
    private TableView<Usuario> tablaUsuarios;
    @FXML
    private TableColumn<Usuario, String> colNombre, colIdentificacion, colTipo;

    private Gimnasio gimnasio;
    private Clase clase;
    private RecepcionistaController recepcionistaController;


    public void setClase(Clase clase) {
        this.clase = clase;
    }

    public void setRecepcionistaController(RecepcionistaController controller) {
        this.recepcionistaController = controller;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        gimnasio = ModelFactory.getInstance().getGimnasio();
        cargarUsuarios();
        colNombre.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getNombre()));
        colIdentificacion.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getIdentificacion()));
        colTipo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getClass().getSimpleName()));
    }

    public void cargarUsuarios() {
        ObservableList<Usuario> usuarios = FXCollections.observableArrayList(gimnasio.getUsuarios());
        tablaUsuarios.setItems(usuarios);
    }

    @FXML
    private void agregarUsuarioAClase() {
        Usuario usuarioSeleccionado = tablaUsuarios.getSelectionModel().getSelectedItem();
        if (usuarioSeleccionado == null) {
            mostrarAlerta("Por favor seleccione un usuario.", Alert.AlertType.WARNING);
            return;
        }

        boolean agregado = gimnasio.agregarUsuarioAClase(usuarioSeleccionado, clase);

        if (agregado) {
            mostrarAlerta("Usuario agregado a la clase correctamente.", Alert.AlertType.INFORMATION);
            if (recepcionistaController != null) {
                recepcionistaController.actualizarTablaClases();
            }
            cerrarVentana();
        } else {
            mostrarAlerta("El usuario ya está registrado en esta clase o no hay cupo.", Alert.AlertType.ERROR);
        }
    }


    @FXML
    private void cerrarVentana() {
        Stage stage = (Stage) tablaUsuarios.getScene().getWindow();
        stage.close();
    }

    private void mostrarAlerta(String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
