
package customer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class MenuController {

    @FXML
    private TableView<MenuItem> menuTableTableView;

    @FXML
    private TableColumn<MenuItem,String> itemNameTableCol;

    @FXML
    private TableColumn<MenuItem,String> categoryTableCol;

    @FXML
    private TableColumn<MenuItem,String> priceTableCol;

    @FXML
    private TableColumn<MenuItem,String> availabilityTableCol;

    @FXML
    private Label detailsLabel;

    @FXML
    private ComboBox<String> selectCategoryComboBox;

    @FXML
    private TextField enterFoodNameTextField;

    @FXML
    public void initialize() {


        itemNameTableCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        categoryTableCol.setCellValueFactory(new PropertyValueFactory<>("category"));

        priceTableCol.setCellValueFactory(new PropertyValueFactory<>("price"));

        availabilityTableCol.setCellValueFactory(new PropertyValueFactory<>("availability"));


        ObservableList<MenuItem> menuList = FXCollections.observableArrayList();

        menuList.add(new MenuItem("Zinger Burger", "Burger", "350", "Available"));
        menuList.add(new MenuItem("Chicken Bucket", "Chicken", "850", "Available"));
        menuList.add(new MenuItem("French Fries", "Snacks", "150", "Available"));
        menuList.add(new MenuItem("Pepsi", "Drinks", "80", "Available"));
        menuList.add(new MenuItem("Hot Wings", "Chicken", "400", "Unavailable"));


        menuTableTableView.setItems(menuList);


        selectCategoryComboBox.setItems(
                FXCollections.observableArrayList(
                        "All", "Burger", "Chicken", "Snacks", "Drinks"
                )
        );

        selectCategoryComboBox.setValue("All");
    }

    @FXML
    public void searchButtonOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void backButtonOnAction(ActionEvent actionEvent) {

    }
}
