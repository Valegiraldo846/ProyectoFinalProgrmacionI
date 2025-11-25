package uniquindio.edu.co.gimnasiouq.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import uniquindio.edu.co.gimnasiouq.factory.ModelFactory;
import uniquindio.edu.co.gimnasiouq.model.Entrenador;
import uniquindio.edu.co.gimnasiouq.model.Gimnasio;
import uniquindio.edu.co.gimnasiouq.model.Horario;

import java.net.URL;
import java.time.LocalTime;
import java.util.ResourceBundle;

public class ModeradorController implements Initializable {

    @FXML
    private TextField txtNombreEntrenador, txtIdentificacionEntrenador;

    @FXML
    private ComboBox<Horario> cmbHorarioEntrenador;

    @FXML
    private TableView<Entrenador> tablaEntrenadores;

    @FXML
    private TableColumn<Entrenador, String> colNombre, colIdentificacion, colHorario;
    @FXML
    private Button btnCerrarSesion;

    private Gimnasio gimnasio;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        gimnasio = ModelFactory.getInstance().getGimnasio();

        // Llenar combo de horarios
        cargarHorarios();

        // Inicializar tabla
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colIdentificacion.setCellValueFactory(new PropertyValueFactory<>("identificacion"));

        // Mostrar horario como texto
        colHorario.setCellValueFactory(cellData -> {
            Horario h = cellData.getValue().getHorario();
            String texto = (h != null)
                    ? h.getDia() + " " + h.getHoraInicio() + " - " + h.getHoraFinal()
                    : "Sin horario";
            return new SimpleStringProperty(texto);
        });

        actualizarTablaEntrenadores();
    }

    @FXML
    public void registrarEntrenador(ActionEvent actionEvent) {

        String nombre = txtNombreEntrenador.getText();
        String identificacion = txtIdentificacionEntrenador.getText();
        Horario horario = cmbHorarioEntrenador.getValue();

        if (nombre.isEmpty() || identificacion.isEmpty() || horario == null) {
            mostrarAlerta("Error", "Debe completar todos los campos.");
            return;
        }

        boolean creado = gimnasio.registrarEntrenador(nombre, identificacion, horario);

        if (creado) {
            mostrarAlerta("Éxito", "Entrenador registrado correctamente.");
            actualizarTablaEntrenadores();
            limpiarCampos();
        } else {
            mostrarAlerta("Error", "Ya existe un entrenador con esa identificación.");
        }
    }

    private void cargarHorarios() {

        ObservableList<Horario> horarios = FXCollections.observableArrayList();

        horarios.add(new Horario(LocalTime.of(6, 0), LocalTime.of(8, 0), "Lunes"));
        horarios.add(new Horario(LocalTime.of(8, 0), LocalTime.of(10, 0), "Martes"));
        horarios.add(new Horario(LocalTime.of(14, 0), LocalTime.of(16, 0), "Miércoles"));
        horarios.add(new Horario(LocalTime.of(16, 0), LocalTime.of(18, 0), "Jueves"));
        horarios.add(new Horario(LocalTime.of(18, 0), LocalTime.of(20, 0), "Viernes"));

        // Mostrar texto legible
        cmbHorarioEntrenador.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Horario h, boolean empty) {
                super.updateItem(h, empty);
                if (empty || h == null) {
                    setText(null);
                } else {
                    setText(h.getDia() + " " + h.getHoraInicio() + " - " + h.getHoraFinal());
                }
            }
        });

        cmbHorarioEntrenador.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Horario h, boolean empty) {
                super.updateItem(h, empty);
                if (empty || h == null) {
                    setText(null);
                } else {
                    setText(h.getDia() + " " + h.getHoraInicio() + " - " + h.getHoraFinal());
                }
            }
        });

        cmbHorarioEntrenador.setItems(horarios);
    }

    public void actualizarTablaEntrenadores() {
        ObservableList<Entrenador> lista =
                FXCollections.observableArrayList(gimnasio.getEntrenadores());
        tablaEntrenadores.setItems(lista);
        tablaEntrenadores.refresh();
    }

    private void limpiarCampos() {
        txtNombreEntrenador.clear();
        txtIdentificacionEntrenador.clear();
        cmbHorarioEntrenador.setValue(null);
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarAlertaC(String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }


    public void cerrarSesion(ActionEvent actionEvent) {
        try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/uniquindio/edu/co/gimnasiouq/view/login.fxml"));
            Parent root = loader.load();

            LoginController loginController = loader.getController();

            Stage stage = (Stage) btnCerrarSesion.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Login - Gimnasio UQ");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            mostrarAlertaC("Error al cerrar sesión.", Alert.AlertType.ERROR);
        }
    }
}
