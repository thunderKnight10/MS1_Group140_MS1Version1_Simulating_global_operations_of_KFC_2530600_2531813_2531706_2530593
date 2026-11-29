package com.example.simulationofkfcoperation;

import com.example.ms1_group140_ms1version1_simulating_global_operations_of_kfc_2530600_2531813_2531706_2530593.HelloApplication;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;

public class KitchenStuffDashBoardViewControler {
    @FXML
    public void initialize() {
    }

    @FXML
    public void handlePendingOrderbutton() {
        openWindow("PendingorderView.fxml", "Pending Orders");
    }

    @FXML
    public void handleTodaysorderbutton() {
        openWindow("TodaysOrderView.fxml", "Today's Orders");
    }

    private void openWindow(String fxmlFile, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(fxmlFile));
            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(new Scene(loader.load()));
            stage.show();
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Could not open " + fxmlFile);
            alert.showAndWait();
        }
    }
}
