package com.example;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class ControladorComensal {
    @FXML
    private Label txtMesa;
    @FXML
    private Button btnCancelar;
    @FXML
    private Button btnConfirmar;
    @FXML
    private Button btnCom1, btnCom2, btnCom3, btnCom4;

    private List<Integer> comensalesAtendidos = new ArrayList<>();

    @FXML
    public void initialize() {
        txtMesa.setText(Comanda.getVar().get("Mesa"));

        // Recuperar lista de comensales atendidos
        String atendidosStr = Comanda.getVar().get("ComensalesAtendidos");
        if (atendidosStr != null) {
            comensalesAtendidos = Arrays.stream(atendidosStr.split(",")).map(Integer::parseInt)
                    .collect(Collectors.toList());
        }
        actualizarEstadoBotones();
    }

    @FXML
    public void seleccionarComensal1() {
        abrirVistaPedido(1);
    }

    @FXML
    public void seleccionarComensal2() {
        abrirVistaPedido(2);
    }

    @FXML
    public void seleccionarComensal3() {
        abrirVistaPedido(3);
    }

    @FXML
    public void seleccionarComensal4() {
        abrirVistaPedido(4);
    }

    private void abrirVistaPedido(int comensal) {
        if (!comensalesAtendidos.contains(comensal)) {
            comensalesAtendidos.add(comensal);
            Comanda.setVar("Comensal", Integer.toString(comensal));
            Comanda.setVar("ComensalesAtendidos",
                    comensalesAtendidos.stream().map(String::valueOf).collect(Collectors.joining(",")));
            actualizarEstadoBotones();
            cambiarVista("confComanda.fxml");
        }
    }

    private void actualizarEstadoBotones() {
        btnCom1.setDisable(comensalesAtendidos.contains(1));
        btnCom2.setDisable(comensalesAtendidos.contains(2));
        btnCom3.setDisable(comensalesAtendidos.contains(3));
        btnCom4.setDisable(comensalesAtendidos.contains(4));
    }

    @FXML
    public void setDatos() {

        txtMesa.setText(Comanda.getVar().get("Mesa"));
    }

    @FXML
    private void cancelar() {
        cambiarVista("/com/example/mesas.fxml");
    }

    private void cambiarVista(String rutaFXML) {
        try {
            URL resource = getClass().getResource(rutaFXML);
            if (resource == null) {
                throw new IOException("El archivo FXML no se encontró en la ruta: " + rutaFXML);
            }

            FXMLLoader loader = new FXMLLoader(resource);
            Parent root = loader.load();

            Stage stage = (Stage) btnCancelar.getScene().getWindow(); // Obtener la ventana actual
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            mostrarMensaje("Error", "No se pudo cargar la vista: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void mostrarMensaje(String titulo, String contenido, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setContentText(contenido);
        alert.showAndWait();
    }

}
