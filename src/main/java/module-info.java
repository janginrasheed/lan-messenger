module at.fhtw.lanmessenger {
    requires javafx.controls;
    requires javafx.fxml;

    opens at.fhtw.lanmessenger.client to javafx.fxml;
    exports at.fhtw.lanmessenger;
    exports at.fhtw.lanmessenger.client;
    exports at.fhtw.lanmessenger.network;
    exports at.fhtw.lanmessenger.utils;
}