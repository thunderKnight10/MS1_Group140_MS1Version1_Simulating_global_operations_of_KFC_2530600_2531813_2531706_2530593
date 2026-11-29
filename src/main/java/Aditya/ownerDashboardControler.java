package Aditya;

import com.example.ms1_group140_ms1version1_simulating_global_operations_of_kfc_2530600_2531813_2531706_2530593.Helper;
import javafx.event.ActionEvent;

import java.io.IOException;

public class ownerDashboard
{
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void signoutonbuttonaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void monitorrevenueonbuttonaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void viewemploycontactonburonaction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent,"com/example/ms1_group140_ms1version1_simulating_global_operations_of_kfc_2530600_2531813_2531706_2530593/owner/view_contactEmploy.fxml");
    }

    @javafx.fxml.FXML
    public void monitoremploysalaryonbuttonaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void setmenupricingonbuttonaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void monitorcomplainonbuttonaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void monitorviewratingsonbuttonaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void monitordailycostonbuttonaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void setdailytargetonbuttonaction(ActionEvent actionEvent) {
    }
}