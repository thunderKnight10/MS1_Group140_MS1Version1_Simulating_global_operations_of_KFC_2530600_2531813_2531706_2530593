package com.example.simulationofkfcoperation;


import javafx.fxml.FXML;

import javafx.scene.control.*;


public class NewOrderViewController {
    @FXML
    private ComboBox<String> PaymentComboBox;
    @FXML
    private TableView<OrderItem> OrderItemTableView;
    @FXML
    private TextField ReciptIdOfCancelationTextField;
    @FXML
    private TableColumn<OrderItem, String> OrderItemNameCol;
    @FXML
    private TextField QuantityTextfield;
    @FXML
    private Label TotalAmountLabel;
    @FXML
    private TableColumn<OrderItem, Integer> OrderItemQuantityCol;
    @FXML
    private ComboBox<String> MenuitemCombobox;
    @FXML
    private TableColumn<OrderItem, Double> OrderItemPerItemPriceCol;
    @FXML
    private TableColumn<OrderItem, Double> OrderItemSubTotalCol;
    @FXML
    private ComboBox<String> DiscountComboBox;
    @FXML
    private Label PayableAmountLabel;



    @FXML
    public void initialize() {

    }

    private void startNewOrder() {

    }

    @FXML
    public void handelAddToOrderButton() {

    }

    @FXML
    public void handelCalculateTotalButton() {

    }

    @FXML
    public void handelApplyDiscountButton() {

    }

    @FXML
    public void hanedlGenerateReciptButton() {

    }

    @FXML
    public void handelViewReciptButton() {

    }

    @FXML
    public void handelSentToKitchenButton() {

    }

    @FXML
    public void handelCancelOrderButton() {
    }


}
