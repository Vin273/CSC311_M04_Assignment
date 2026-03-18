module edu.farmingdale.csc311_m04_assignment {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.farmingdale.csc311_m04_assignment to javafx.fxml;
    exports edu.farmingdale.csc311_m04_assignment;
}