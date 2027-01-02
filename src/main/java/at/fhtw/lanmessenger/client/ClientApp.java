package at.fhtw.lanmessenger.client;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ClientApp extends Application {
    public static final String STYLESHEET_PATH = "/at/fhtw/lanmessenger/css/styles.css";
    private static final String WINDOW_TITLE = "LAN Messenger";
    private static final double MIN_WIDTH = 400;
    private static final double MIN_HEIGHT = 500;

    @Override
    public void start(Stage primaryStage) {
        LoginController loginController = new LoginController(primaryStage);
        Scene loginScene = loginController.createScene();

        primaryStage.setTitle(WINDOW_TITLE);
        primaryStage.setScene(loginScene);
        primaryStage.setMinWidth(MIN_WIDTH);
        primaryStage.setMinHeight(MIN_HEIGHT);
        primaryStage.show();
    }

    @Override
    public void stop() {
        System.out.println("Application closing...");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
