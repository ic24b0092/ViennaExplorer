module org.viennaexplorer.viennaexplorer {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.viennaexplorer.viennaexplorer to javafx.fxml;
    exports org.viennaexplorer.viennaexplorer;
}