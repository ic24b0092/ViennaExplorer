module org.viennaexplorer.viennaexplorer {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.xml;


    opens org.viennaexplorer.viennaexplorer to javafx.fxml;
    exports org.viennaexplorer.viennaexplorer;
}