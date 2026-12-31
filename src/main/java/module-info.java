module at.fhtw.lanmessenger {
    requires javafx.controls;
    requires javafx.fxml;


    opens at.fhtw.lanmessenger to javafx.fxml;
    exports at.fhtw.lanmessenger;
}