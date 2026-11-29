package com.example.simulationofkfcoperation;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;
import java.util.List;

public class PendingorderViewControler {

    @FXML
    private TextField OrderIdTextField;
    @FXML
    private TableColumn<Order, String> PendingOrderViewOrderIdTableViewcol;
    @FXML
    private TableColumn<Order, String> PendingOrderViewServerdtimeTableViewcol;
    @FXML
    private TableColumn<Order, Integer> PendingOrderViewOrderQuantityTableViewcol;
    @FXML
    private Label OrderDetailsLabel;
    @FXML
    private TextField ReadyOrderIdTextField;
    @FXML
    private TableView<Order> PendingOrderViewTableView;
    @FXML
    private TableColumn<Order, String> PendingOrderFoodItemTableViewcol;

    @FXML
    public void initialize() {
        PendingOrderViewOrderIdTableViewcol.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        PendingOrderFoodItemTableViewcol.setCellValueFactory(new PropertyValueFactory<>("foodItems"));
        PendingOrderViewOrderQuantityTableViewcol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        PendingOrderViewServerdtimeTableViewcol.setCellValueFactory(new PropertyValueFactory<>("orderTime"));

        handelRefreshOrderbutton();
    }


    @FXML
    public void handelRefreshOrderbutton() {
        List<Order> activeOrders = new ArrayList<>();
        for (Order o : OrderFileManager.loadOrders()) {
            if (!o.getStatus().equals("Completed")) {
                activeOrders.add(o);
            }
        }
        PendingOrderViewTableView.setItems(FXCollections.observableArrayList(activeOrders));
    }


    @FXML
    public void handelViewDetailsbutton() {
        String id = OrderIdTextField.getText();
        Order selected = PendingOrderViewTableView.getSelectionModel().getSelectedItem();

        if (id.isEmpty() && selected != null) {
            id = selected.getOrderId();
        }

        for (Order o : OrderFileManager.loadOrders()) {
            if (o.getOrderId().equals(id)) {
                OrderDetailsLabel.setText(o.toString());
                return;
            }
        }
        OrderDetailsLabel.setText("Order not found.");
    }


    @FXML
    public void handelStartPreparingbutton() {
        String id = OrderIdTextField.getText();
        Order selected = PendingOrderViewTableView.getSelectionModel().getSelectedItem();

        if (id.isEmpty() && selected != null) {
            id = selected.getOrderId();
        }

        List<Order> orders = OrderFileManager.loadOrders();
        for (Order o : orders) {
            if (o.getOrderId().equals(id) && o.getStatus().equals("Pending")) {
                o.setStatus("Preparing");
                OrderFileManager.saveOrders(orders);
                OrderDetailsLabel.setText("Preparing: " + id);
                handelRefreshOrderbutton();
                return;
            }
        }
        new Alert(Alert.AlertType.INFORMATION, "Select a Pending order first.").showAndWait();
    }


    @FXML
    public void handelMarkAsReadybutton() {
        String id = ReadyOrderIdTextField.getText();
        Order selected = PendingOrderViewTableView.getSelectionModel().getSelectedItem();

        if (id.isEmpty() && selected != null) {
            id = selected.getOrderId();
        }

        List<Order> orders = OrderFileManager.loadOrders();
        for (Order o : orders) {
            if (o.getOrderId().equals(id) && o.getStatus().equals("Preparing")) {
                o.setStatus("Ready");
                OrderFileManager.saveOrders(orders);
                ReadyOrderIdTextField.clear();
                OrderDetailsLabel.setText("Ready: " + id);
                handelRefreshOrderbutton();
                return;
            }
        }
        new Alert(Alert.AlertType.INFORMATION, "Select a Preparing order first.").showAndWait();
    }
}
