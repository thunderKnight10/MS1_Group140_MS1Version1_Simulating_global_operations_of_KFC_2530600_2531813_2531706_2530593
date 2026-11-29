module com.example.ms1_group140_ms1version1_simulating_global_operations_of_kfc_2530600_2531813_2531706_2530593 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.desktop;


    opens com.example.ms1_group140_ms1version1_simulating_global_operations_of_kfc_2530600_2531813_2531706_2530593 to javafx.fxml;
    opens customer to javafx.fxml;
    opens deliveryrider to javafx.fxml;
    exports com.example.ms1_group140_ms1version1_simulating_global_operations_of_kfc_2530600_2531813_2531706_2530593;

}