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
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import uniquindio.edu.co.gimnasiouq.factory.ModelFactory;
import uniquindio.edu.co.gimnasiouq.model.*;

import java.net.URL;
import java.util.ResourceBundle;

public class RecepcionistaController implements Initializable {


    @FXML
    private TextField txtIdentificacionAcceso, txtNombreAcceso, txtTelefonoAcceso, txtEdadAcceso, txtTipoUsuarioAcceso, txtMembresiaAcceso, txtEstadoAcceso;
    @FXML
    private TextField userTxtName, userTxtIdentificacion, userTxtTelefono, userTxtEdad;
    @FXML
    private ComboBox<String> usuarioCmbTipoUsuario;
    @FXML
    private TableView<Usuario> tablaUsuarios;
    @FXML
    private TableColumn<Usuario, String> colNombre, colIdentificacion, colTelefono, colTipo;
    @FXML
    private TableColumn<Usuario, Integer> colEdad;

    @FXML
    private ComboBox<String> cmbNuevaMembresia;

    @FXML
    private TextField txtIdentificacionAsignar;

    private ObservableList<Usuario> listaObservableUsuarios;
    @FXML
    private ComboBox<String> cmbTipoUsuario;

    @FXML
    private TextField txtNombre, txtIdentificacion, txtEdad, txtTelefono;

    @FXML
    private TableColumn<Usuario, String> colMembresia;

    @FXML
    private TableColumn<Usuario, String> colEstado;
    @FXML
    private TextField txtClaseNombre, txtClaseHorario, txtClaseCupo;

    @FXML
    private ComboBox<String> comboClaseTipo;

    @FXML
    private TableView<Clase> tablaClases;

    @FXML
    private TableColumn<Clase, String> colClaseNombre, colClaseTipo, colClaseHorario;

    @FXML
    private TableColumn<Clase, Integer> colClaseCupo;

    @FXML
    private TableColumn<Clase, String> colClaseAcciones;

    @FXML
    private Button btnCerrarSesion;

    private Gimnasio gimnasio;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        gimnasio = ModelFactory.getInstance().getGimnasio();
        actualizarTablaUsuarios();
        actualizarTablaClases();

        cmbTipoUsuario.getItems().addAll("Estudiante", "Trabajador UQ", "Externo");

        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colIdentificacion.setCellValueFactory(new PropertyValueFactory<>("identificacion"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));

        // Tipo de usuario (Estudiante, TrabajadorUQ, Externo)
        colTipo.setCellValueFactory(cellData -> {
            String tipo = cellData.getValue().getClass().getSimpleName();
            return new SimpleStringProperty(tipo);
        });

        // Tipo de membresía REAL (clase que hereda de Membresía)
        colMembresia.setCellValueFactory(cellData -> {
            Membresia m = cellData.getValue().getMembresia();
            String tipo = (m != null) ? m.getClass().getSimpleName() : "Sin membresía";
            return new SimpleStringProperty(tipo);
        });

        // Estado de la membresía
        colEstado.setCellValueFactory(cellData -> {
            Membresia m = cellData.getValue().getMembresia();
            String estado = (m != null) ? (m.isEstado() ? "Activa" : "Inactiva") : "N/A";
            return new SimpleStringProperty(estado);
        });

        tablaUsuarios.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                userTxtName.setText(newSelection.getNombre());
                userTxtIdentificacion.setText(newSelection.getIdentificacion());
                userTxtTelefono.setText(newSelection.getTelefono());
                userTxtEdad.setText(String.valueOf(newSelection.getEdad()));
            }
        });

        comboClaseTipo.getItems().addAll("Spinning", "Yoga", "Zumba");

        // TABLA DE CLASES
        colClaseNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colClaseTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colClaseHorario.setCellValueFactory(new PropertyValueFactory<>("horario"));
        colClaseCupo.setCellValueFactory(new PropertyValueFactory<>("cupoMaximo"));

        // Columna de acciones
        colClaseAcciones.setCellFactory(col -> new TableCell<Clase, String>() {
            private final Button btnRegistrar = new Button("Registrar Usuario");
            private final Button btnVerInscritos = new Button("Ver Inscritos");
            private final HBox container = new HBox(5, btnRegistrar, btnVerInscritos);

            {
                btnRegistrar.setOnAction(event -> {
                    Clase claseSeleccionada = getTableView().getItems().get(getIndex());
                    abrirVentanaSeleccionUsuario(claseSeleccionada);
                });

                btnVerInscritos.setOnAction(event -> {
                    Clase claseSeleccionada = getTableView().getItems().get(getIndex());
                    abrirVentanaUsuariosInscritos(claseSeleccionada);
                });

                container.setStyle("-fx-alignment: center;");
            }

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(container);
                }
            }
        });

    }

    @FXML
    private void registrarUsuario() {

        String tipo = cmbTipoUsuario.getValue();
        String nombre = txtNombre.getText();
        String id = txtIdentificacion.getText();
        String edadText = txtEdad.getText();
        String telefono = txtTelefono.getText();

        Usuario nuevoUsuario = null;

        if (tipo == null || nombre.isEmpty() || id.isEmpty() || telefono.isEmpty() || edadText.isEmpty()) {
            mostrarAlerta("Por favor complete todos los campos y seleccione un tipo de usuario.", Alert.AlertType.WARNING);
            return;
        }

        int edad = Integer.parseInt(edadText);

        switch (tipo) {
            case "Estudiante":
                nuevoUsuario = new Estudiante(nombre, id, telefono, edad);
                break;

            case "Trabajador UQ":
                nuevoUsuario = new TrabajadorUQ(nombre, id, telefono, edad);
                break;

            case "Externo":
                nuevoUsuario = new Externo(nombre, id, telefono, edad);
                break;

            default:
                nuevoUsuario = null;
        }

        if (nuevoUsuario != null && tipo.equals("Estudiante")) {
            if (gimnasio.crearEstudiante((Estudiante) nuevoUsuario) != null) {
                mostrarAlerta("Usuario registrado con éxito", Alert.AlertType.INFORMATION);
            } else {
                mostrarAlerta("Usuario con ese ID ya existe", Alert.AlertType.ERROR);
            }

        } else if (nuevoUsuario != null && tipo.equals("Trabajador UQ")) {
            if (gimnasio.crearTrabajadorUQ((TrabajadorUQ) nuevoUsuario) != null) {
                mostrarAlerta("Usuario registrado con éxito", Alert.AlertType.INFORMATION);
            } else {
                mostrarAlerta("Usuario con ese ID ya existe", Alert.AlertType.ERROR);
            }

        } else if (nuevoUsuario != null && tipo.equals("Externo")) {
            if (gimnasio.crearExterno((Externo) nuevoUsuario) != null) {
                mostrarAlerta("Usuario registrado con éxito", Alert.AlertType.INFORMATION);
            } else {
                mostrarAlerta("Usuario con ese ID ya existe", Alert.AlertType.ERROR);
            }
        } else {
            mostrarAlerta("Seleccione un tipo de usuario válido", Alert.AlertType.ERROR);
        }

        actualizarTablaUsuarios();
        limpiarCamposRegistro();
    }

    public void actualizarUsuario(ActionEvent actionEvent) {

        Usuario usuarioSeleccionado = tablaUsuarios.getSelectionModel().getSelectedItem();

        if (usuarioSeleccionado == null) {
            mostrarAlerta("Seleccione un usuario para actualizar.", Alert.AlertType.WARNING);
            return;
        }

        String nombre = userTxtName.getText();
        String identificacion = userTxtIdentificacion.getText();
        String telefono = userTxtTelefono.getText();
        String edadText = userTxtEdad.getText();

        if (nombre.isEmpty() || identificacion.isEmpty() || telefono.isEmpty() || edadText.isEmpty()) {
            mostrarAlerta("Por favor complete todos los campos.", Alert.AlertType.WARNING);
            return;
        }

        int edad = Integer.parseInt(edadText);

        usuarioSeleccionado.setNombre(nombre);
        usuarioSeleccionado.setIdentificacion(identificacion);
        usuarioSeleccionado.setTelefono(telefono);
        usuarioSeleccionado.setEdad(edad);

        gimnasio.actualizarUsuario(identificacion, usuarioSeleccionado);

        mostrarAlerta("Usuario actualizado con éxito.", Alert.AlertType.INFORMATION);
        tablaUsuarios.refresh();
        limpiarCamposUsuario();
    }

    public void eliminarUsuario(ActionEvent actionEvent) {
        Usuario usuarioSeleccionado = tablaUsuarios.getSelectionModel().getSelectedItem();

        if (usuarioSeleccionado == null) {
            mostrarAlerta("Seleccione un usuario para eliminar", Alert.AlertType.WARNING);
            return;
        }

        boolean eliminado = gimnasio.eliminarUsuario(usuarioSeleccionado.getIdentificacion());

        if (eliminado) {
            mostrarAlerta("Usuario eliminado con éxito", Alert.AlertType.INFORMATION);
            actualizarTablaUsuarios();
        } else {
            mostrarAlerta("No se encontró el usuario a eliminar", Alert.AlertType.ERROR);
        }

    }

    public void crearClase(ActionEvent actionEvent) {
        String nombre = txtClaseNombre.getText();
        String tipo = comboClaseTipo.getValue();
        String horario = txtClaseHorario.getText();
        String cupoText = txtClaseCupo.getText();

        if (nombre.isEmpty() || tipo == null || horario.isEmpty() || cupoText.isEmpty()) {
            mostrarAlerta("Por favor complete todos los campos.", Alert.AlertType.WARNING);
            return;
        }

        int cupoMaximo;

        try {
            cupoMaximo = Integer.parseInt(cupoText);
        } catch (NumberFormatException e) {
            mostrarAlerta("El cupo debe ser un número válido.", Alert.AlertType.ERROR);
            return;
        }

        boolean creada = gimnasio.crearClase(nombre, tipo, horario, cupoMaximo);

        if (creada) {
            mostrarAlerta("Clase creada con éxito", Alert.AlertType.INFORMATION);
            actualizarTablaClases();
            limpiarCamposClase();
        } else {
            mostrarAlerta("Ya existe una clase con ese nombre.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    public void buscarUsuarioPorIdentificacion(ActionEvent actionEvent) {
        String id = txtIdentificacionAcceso.getText().trim();
        if (id.isEmpty()) {
            mostrarAlerta("Por favor ingrese una identificación para buscar.", Alert.AlertType.WARNING);
            return;
        }

        Usuario usuario = gimnasio.encontrarUsuario(id);

        if (usuario == null) {
            mostrarAlerta("Usuario no encontrado.", Alert.AlertType.ERROR);
            limpiarCamposAcceso();
        } else {
            txtNombreAcceso.setText(usuario.getNombre());
            txtTelefonoAcceso.setText(usuario.getTelefono());
            txtEdadAcceso.setText(String.valueOf(usuario.getEdad()));
            txtTipoUsuarioAcceso.setText(usuario.getClass().getSimpleName());

            // Obtener membresía y estado si existe
            Membresia membresia = usuario.getMembresia();
            if (membresia != null) {
                txtMembresiaAcceso.setText(membresia.getClass().getSimpleName());
                txtEstadoAcceso.setText(membresia.isEstado() ? "Activa" : "Inactiva");
            } else {
                txtMembresiaAcceso.setText("Sin membresía");
                txtEstadoAcceso.setText("N/A");
            }
        }
    }


    private void mostrarAlerta(String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }



    public void reservarClase(ActionEvent actionEvent) {}

    public void validarAcceso(ActionEvent actionEvent) {}

    public void reporteUsuariosActivos(ActionEvent actionEvent) {}

    public void reporteClasesMasReservadas(ActionEvent actionEvent) {}

    public void reporteVencimientoMembresias(ActionEvent actionEvent) {}

    public void asignarMembresia(ActionEvent actionEvent) {}

    private void limpiarCamposRegistro() {
        txtNombre.clear();
        txtIdentificacion.clear();
        txtEdad.clear();
        txtTelefono.clear();
        cmbTipoUsuario.getSelectionModel().clearSelection();
    }

    private void limpiarCamposUsuario() {
        userTxtName.clear();
        userTxtIdentificacion.clear();
        userTxtTelefono.clear();
        userTxtEdad.clear();
    }

    private void limpiarCamposAcceso() {
        txtNombreAcceso.clear();
        txtTelefonoAcceso.clear();
        txtEdadAcceso.clear();
        txtTipoUsuarioAcceso.clear();
        txtMembresiaAcceso.clear();
        txtEstadoAcceso.clear();
    }

    @FXML
    private void asignarBasico(ActionEvent e) {
        abrirVentanaAsignar("BASICO");
    }

    @FXML
    private void asignarVIP(ActionEvent e) {
        abrirVentanaAsignar("VIP");
    }

    @FXML
    private void asignarPremium(ActionEvent e) {
        abrirVentanaAsignar("PREMIUM");
    }


    private void abrirVentanaAsignar(String tipoMembresia) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/uniquindio/edu/co/gimnasiouq/view/asignarMembresia.fxml"));
            Parent root = loader.load();

            AsignarMembresiaController controller = loader.getController();
            controller.setTipoMembresia(tipoMembresia);


            // <-- Pasar referencia del controller padre para que el modal pueda refrescar la tabla
            controller.setRecepcionistaController(this);

            Stage stage = new Stage();
            stage.setTitle("Asignar Membresía");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void abrirVentanaSeleccionUsuario(Clase clase) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/uniquindio/edu/co/gimnasiouq/view/seleccionarUsuario.fxml"));
            Parent root = loader.load();

            SeleccionarUsuarioController controller = loader.getController();
            controller.setClase(clase);
            controller.setRecepcionistaController(this); // Para refrescar tablas si es necesario

            Stage stage = new Stage();
            stage.setTitle("Seleccionar Usuario para la clase: " + clase.getNombre());
            stage.setScene(new Scene(root));
            stage.initModality(javafx.stage.Modality.APPLICATION_MODAL);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void abrirVentanaUsuariosInscritos(Clase clase) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/uniquindio/edu/co/gimnasiouq/view/usuariosInscritos.fxml"));
            Parent root = loader.load();

            UsuariosInscritosController controller = loader.getController();
            controller.setClase(clase);

            Stage stage = new Stage();
            stage.setTitle("Usuarios Inscritos en la clase: " + clase.getNombre());
            stage.setScene(new Scene(root));
            stage.initModality(javafx.stage.Modality.APPLICATION_MODAL);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    public void actualizarTablaUsuarios() {
        if (gimnasio != null) {
            listaObservableUsuarios = FXCollections.observableArrayList(gimnasio.getUsuarios());
            tablaUsuarios.setItems(listaObservableUsuarios);
            tablaUsuarios.refresh();
        }
    }
    public void actualizarTablaClases() {
        if (gimnasio != null) {
            ObservableList<Clase> listaClases =
                    FXCollections.observableArrayList(gimnasio.getClases());
            tablaClases.setItems(listaClases);
            tablaClases.refresh();
        }
    }

    private void limpiarCamposClase() {
        txtClaseNombre.clear();
        txtClaseHorario.clear();
        txtClaseCupo.clear();
        comboClaseTipo.getSelectionModel().clearSelection();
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
            mostrarAlerta("Error al cerrar sesión.", Alert.AlertType.ERROR);
        }
    }
}
