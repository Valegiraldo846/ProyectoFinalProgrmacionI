package uniquindio.edu.co.gimnasiouq.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import uniquindio.edu.co.gimnasiouq.factory.ModelFactory;
import uniquindio.edu.co.gimnasiouq.model.*;

import java.time.LocalDate;

public class AsignarMembresiaController {

    private String tipoMembresiaConcreta;

    @FXML
    private ComboBox<TipoMembresia> comboTipo;

    @FXML
    private ComboBox<Usuario> comboUsuarios;

    @FXML
    private DatePicker fechaInicioPicker;

    @FXML
    private DatePicker fechaFinPicker;

    @FXML
    private TextField txtCosto;

    private Gimnasio gimnasio;

    // referencia al controller padre para refrescar la tabla
    private RecepcionistaController recepcionistaController;

    public void initialize() {
        gimnasio = ModelFactory.getInstance().getGimnasio();
        comboUsuarios.getItems().setAll(gimnasio.getUsuarios());
        // --- (tu initialize actual: cell factories, converters, listeners, etc.)
        comboTipo.getItems().setAll(TipoMembresia.values());
        comboTipo.setStyle("-fx-background-color: #2a2a2a;");
        comboTipo.setCellFactory(listView -> new ListCell<TipoMembresia>() {
            @Override
            protected void updateItem(TipoMembresia item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : formatearTipo(item));
                setStyle("-fx-background-color: #2a2a2a; -fx-text-fill: white;");
            }
        });
        comboTipo.setButtonCell(new ListCell<TipoMembresia>() {
            @Override
            protected void updateItem(TipoMembresia item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : formatearTipo(item));
                setStyle("-fx-background-color: #2a2a2a; -fx-text-fill: white;");
            }
        });
        comboTipo.setConverter(new javafx.util.StringConverter<TipoMembresia>() {
            @Override
            public String toString(TipoMembresia object) {
                return object == null ? "" : formatearTipo(object);
            }
            @Override
            public TipoMembresia fromString(String string) { return null; }
        });
        comboTipo.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                txtCosto.setText(String.valueOf(getCostoPorTipo(newVal)));
                if (fechaInicioPicker.getValue() != null) {
                    fechaFinPicker.setValue(calcularFechaFin(newVal, fechaInicioPicker.getValue()));
                }
            }
        });
        fechaInicioPicker.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && comboTipo.getValue() != null) {
                fechaFinPicker.setValue(calcularFechaFin(comboTipo.getValue(), newVal));
            }
        });

        // comboUsuarios styling + cell factory
        comboUsuarios.setStyle("-fx-background-color: #2a2a2a;");
        comboUsuarios.setCellFactory(listView -> new ListCell<Usuario>() {
            @Override
            protected void updateItem(Usuario item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getNombre());
                setStyle("-fx-background-color: #2a2a2a; -fx-text-fill: white;");
            }
        });
        comboUsuarios.setButtonCell(new ListCell<Usuario>() {
            @Override
            protected void updateItem(Usuario item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getNombre());
                setStyle("-fx-background-color: #2a2a2a; -fx-text-fill: white;");
            }
        });
        comboUsuarios.setConverter(new javafx.util.StringConverter<Usuario>() {
            @Override
            public String toString(Usuario user) {
                return user == null ? "" : user.getNombre();
            }
            @Override
            public Usuario fromString(String string) { return null; }
        });
    }

    // Setter usado por el controller padre
    public void setRecepcionistaController(RecepcionistaController controller) {
        this.recepcionistaController = controller;
    }

    public void setTipoMembresia(String tipo) {
        this.tipoMembresiaConcreta = tipo;
        // opcional: fijar alguna visual (deshabilitar selección concreta si quieres)
    }

    private double getCostoPorTipo(TipoMembresia tipo) {
        return switch (tipo) {
            case MENSUAL -> 20000;
            case TRIMESTRAL -> 55000;
            case ANUAL -> 200000;
        };
    }

    @FXML
    private void asignarMembresia() {

        Usuario usuario = comboUsuarios.getValue();
        TipoMembresia tipo = comboTipo.getValue();

        if (usuario == null || tipo == null || fechaInicioPicker.getValue() == null || fechaFinPicker.getValue() == null) {
            mostrarAlerta("Debe completar todos los campos.");
            return;
        }

        Membresia membresia;

        switch (tipoMembresiaConcreta) {
            case "BASICO" -> membresia = new MembresiaBasica();
            case "VIP" -> membresia = new MembresiaVip();
            case "PREMIUM" -> membresia = new MembresiaPremium();
            default -> {
                mostrarAlerta("Error: tipo de membresía no reconocido.");
                return;
            }
        }

        // completar atributos
        membresia.setTipo(tipo);
        membresia.setCosto(Double.parseDouble(txtCosto.getText()));
        membresia.setFechaInicio(fechaInicioPicker.getValue());
        membresia.setFechaVencimiento(fechaFinPicker.getValue());
        membresia.setEstado(true);

        // asignar en el modelo
        gimnasio.asignarMembresiaAUsuario(usuario, membresia);

        // refrescar tabla en la vista principal
        if (recepcionistaController != null) {
            recepcionistaController.actualizarTablaUsuarios(); // actualiza items
        }

        // cerrar esta ventana
        Stage stage = (Stage) txtCosto.getScene().getWindow();
        stage.close();

        mostrarAlerta("Membresía asignada correctamente.");
    }

    private void mostrarAlerta(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private LocalDate calcularFechaFin(TipoMembresia tipo, LocalDate inicio) {
        return switch (tipo) {
            case MENSUAL -> inicio.plusMonths(1);
            case TRIMESTRAL -> inicio.plusMonths(3);
            case ANUAL -> inicio.plusYears(1);
        };
    }

    private String formatearTipo(TipoMembresia tipo) {
        return switch (tipo) {
            case MENSUAL -> "Mensual";
            case TRIMESTRAL -> "Trimestral";
            case ANUAL -> "Anual";
        };
    }
}
