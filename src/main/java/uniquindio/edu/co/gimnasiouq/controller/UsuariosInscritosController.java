package uniquindio.edu.co.gimnasiouq.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;
import uniquindio.edu.co.gimnasiouq.model.Clase;
import uniquindio.edu.co.gimnasiouq.model.Usuario;

import java.net.URL;
import java.util.ResourceBundle;

public class UsuariosInscritosController implements Initializable {

    @FXML
    private TableView<Usuario> tablaUsuarios;
    @FXML
    private TableColumn<Usuario, String> colNombre, colIdentificacion, colTipo;

    private Clase clase;

    public void setClase(Clase clase) {
        this.clase = clase;
        cargarUsuariosInscritos();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colNombre.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getNombre()));
        colIdentificacion.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getIdentificacion()));
        colTipo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getClass().getSimpleName()));
    }

    private void cargarUsuariosInscritos() {
        if (clase != null) {
            ObservableList<Usuario> inscritos = FXCollections.observableArrayList(clase.getInscritos());
            tablaUsuarios.setItems(inscritos);
        }
    }

    @FXML
    private void cerrarVentana() {
        Stage stage = (Stage) tablaUsuarios.getScene().getWindow();
        stage.close();
    }
}
