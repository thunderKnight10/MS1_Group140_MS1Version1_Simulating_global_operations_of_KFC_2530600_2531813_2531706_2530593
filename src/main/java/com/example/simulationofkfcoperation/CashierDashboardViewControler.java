package com.example.simulationofkfcoperation;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;

public class CashierDashboardViewControler
{
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleViewMenuButton() {
        openScreen("ViewMenu.fxml");
    }

    @javafx.fxml.FXML
    public void handleNewOrderButton() {
        openScreen("NewOrderView.fxml");
    }
    private void openScreen(String fxmlName) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(fxmlName));
            Scene scene = new Scene(loader.load());
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(null);
            alert.setContentText("Could not open " + fxmlName);
            alert.showAndWait();
        }
    }
}

