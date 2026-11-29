package com.example.ms1_group140_ms1version1_simulating_global_operations_of_kfc_2530600_2531813_2531706_2530593;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("owner-dashboard.fxml"));
        System.out.println(HelloApplication.class.getResource("owner-dashboard.fxml")); // Replace with your exact fxml filename

        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("KFC Simulator");
        stage.setScene(scene);
        stage.show();
    }
}
