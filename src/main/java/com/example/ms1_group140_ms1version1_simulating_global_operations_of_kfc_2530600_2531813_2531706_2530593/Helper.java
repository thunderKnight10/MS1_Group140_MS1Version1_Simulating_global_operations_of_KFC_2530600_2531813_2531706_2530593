package com.example.ms1_group140_ms1version1_simulating_global_operations_of_kfc_2530600_2531813_2531706_2530593;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Helper {

    public static void sceneSwitcher(ActionEvent actionEvent, String path) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(path));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage)(((Node) actionEvent.getSource()).getScene().getWindow());
        stage.setTitle("KFC Simulator");
        stage.setScene(scene);
        stage.show();

    }
}