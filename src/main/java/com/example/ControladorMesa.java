package com.example;

import java.io.IOException;
import java.util.List;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class ControladorMesa {

    @FXML
    private GridPane gridMesas, gridTerraza;
    @FXML
    private List<Button> botonesMesas;
    @FXML
    private Button mesa1, mesa2, mesa3, mesa4, mesa5, mesa6, mesa7, mesa8, mesa9, mesa10, mesa11, mesa12;
    @FXML
    private Button mesaT1, mesaT2, mesaT3, mesaT4, mesaT5, mesaT6;
    @FXML
    private Label txtCamarero;

    @FXML
    public void initialize() {
        txtCamarero.setText("Camarero: " + Comanda.getVar().get("Camarero"));
        cargarBotonesMesas();

    }

    // Método para cargar y asignar eventos a los botones de las mesas
    private void cargarBotonesMesas() {
        botonesMesas = List.of(
                // Botones de las mesas en el interior
                mesa1, mesa2, mesa3, mesa4, mesa5, mesa6, mesa7, mesa8, mesa9, mesa10, mesa11, mesa12,
                // Botones de las mesas en la terraza
                mesaT1, mesaT2, mesaT3, mesaT4, mesaT5, mesaT6);

        for (Button mesa : botonesMesas) {
            mesa.setOnAction(event -> {
                String mesaSeleccionada = mesa.getText();
                String ubicacion = botonesMesas.indexOf(mesa) < 12 ? "Sala" : "Terraza";

                Comanda.setVar("Mesa", ubicacion + " " + mesaSeleccionada);
                mostrarMensaje("Mesa Seleccionada", "Has seleccionado la " + mesaSeleccionada,
                        Alert.AlertType.INFORMATION);

                cambiarVista("/com/example/seleComensal.fxml");
            });
        }
    }

    public void cambiarVista(String nuevaScena) {
        FXMLLoader carga = new FXMLLoader(App.class.getResource(nuevaScena));
        Parent root;
        try {
            root = carga.load();

            Stage stage = (Stage) mesa1.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Método para mostrar alertas al usuario
    private void mostrarMensaje(String titulo, String contenido, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setContentText(contenido);
        alert.showAndWait();
    }

}
