package com.example.simulationofkfcoperation;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class ViewReciptCopntroller {
    @FXML
    private TableColumn<Receipt, Double> ReciptDisplayPriceTableViewCol;
    @FXML
    private TableView<Receipt> ReciptDisplayTableView;
    @FXML
    private TableColumn<Receipt, String> ReciptDisplayIdTableViewCol;

    @FXML
    public void initialize() {

    }
}
