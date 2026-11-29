package com.example.simulationofkfcoperation;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;
import java.util.List;

public class ViewMenuController {
    @FXML
    private TableColumn<MenuItem, String> MenuTableViewCatagoryCol;
    @FXML
    private TableColumn<MenuItem, Double> MenuTableViewPriceCol;
    @FXML
    private TableView<MenuItem> MenuTableView;
    @FXML
    private TableColumn<MenuItem, String> MenuTableViewNameCol;

    @FXML
    public void initialize() {

    }
}

