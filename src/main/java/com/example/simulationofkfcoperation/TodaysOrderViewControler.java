package com.example.simulationofkfcoperation;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TodaysOrderViewControler {

    @FXML
    private TableColumn<Order, String> TodaysOrderOrderNumberTableviewcol;
    @FXML
    private TableColumn<Order, Integer> TodaysOrderFoodQuantityTableviewcol;
    @FXML
    private TextField TodaysOrderOrderId;
    @FXML
    private TableColumn<Order, String> TodaysOrderTimeOfOrderingTableviewcol;
    @FXML
    private TableView<Order> TodaysOrderTableview;
    @FXML
    private Label TodaysorderDetailsLabel;
    @FXML
    private TableColumn<Order, String> TodaysOrderFoodItemsTableviewcol;
    @FXML
    private TableColumn<Order, String> TodaysOrderOrderStatusTableviewcol;

    @FXML
    public void initialize() {
        TodaysOrderOrderNumberTableviewcol.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        TodaysOrderFoodItemsTableviewcol.setCellValueFactory(new PropertyValueFactory<>("foodItems"));
        TodaysOrderFoodQuantityTableviewcol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        TodaysOrderTimeOfOrderingTableviewcol.setCellValueFactory(new PropertyValueFactory<>("orderTime"));
        TodaysOrderOrderStatusTableviewcol.setCellValueFactory(new PropertyValueFactory<>("status"));

        handelTodaysorderrefresh();
    }

    // 1. Refresh table with today's orders
    @FXML
    public void handelTodaysorderrefresh() {
        String today = LocalDate.now().toString();
        List<Order> todayOrders = new ArrayList<>();

        for (Order o : OrderFileManager.loadOrders()) {
            if (o.getOrderDate().equals(today)) {
                todayOrders.add(o);
            }
        }

        TodaysOrderTableview.setItems(FXCollections.observableArrayList(todayOrders));
        TodaysorderDetailsLabel.setText("Today's orders: " + todayOrders.size());
    }


    @FXML
    public void handelTodaysOrderSearchbutton() {
        String id = TodaysOrderOrderId.getText();
        Order selected = TodaysOrderTableview.getSelectionModel().getSelectedItem();

        if (id.isEmpty() && selected != null) {
            id = selected.getOrderId();
        }

        for (Order o : OrderFileManager.loadOrders()) {
            if (o.getOrderId().equals(id)) {
                TodaysOrderTableview.setItems(FXCollections.observableArrayList(o));
                TodaysorderDetailsLabel.setText(o.toString());
                return;
            }
        }

        TodaysorderDetailsLabel.setText("Order not found.");
    }

    // 3. View status of order
    @FXML
    public void handelTodaysSearchStatusbutton() {
        String id = TodaysOrderOrderId.getText();
        Order selected = TodaysOrderTableview.getSelectionModel().getSelectedItem();

        if (id.isEmpty() && selected != null) {
            id = selected.getOrderId();
        }

        for (Order o : OrderFileManager.loadOrders()) {
            if (o.getOrderId().equals(id)) {
                TodaysorderDetailsLabel.setText("Status: " + o.getStatus());
                return;
            }
        }

        TodaysorderDetailsLabel.setText("Select an order or type an Order ID.");
    }

    // 4. Ready -> Completed
    @FXML
    public void handelTodaysOrderCompletebutton() {
        String id = TodaysOrderOrderId.getText();
        Order selected = TodaysOrderTableview.getSelectionModel().getSelectedItem();

        if (id.isEmpty() && selected != null) {
            id = selected.getOrderId();
        }

        List<Order> orders = OrderFileManager.loadOrders();
        for (Order o : orders) {
            if (o.getOrderId().equals(id) && o.getStatus().equals("Ready")) {
                o.setStatus("Completed");
                OrderFileManager.saveOrders(orders);
                TodaysOrderOrderId.clear();
                TodaysorderDetailsLabel.setText("Completed: " + id);
                handelTodaysorderrefresh();
                return;
            }
        }

        new Alert(Alert.AlertType.INFORMATION, "Select a Ready order first.").showAndWait();
    }
}
