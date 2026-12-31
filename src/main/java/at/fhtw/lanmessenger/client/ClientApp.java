package at.fhtw.lanmessenger.client;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.net.URL;

public class ClientApp extends Application {
    public static final String STYLESHEET_PATH = "/at/fhtw/lanmessenger/css/styles.css";
    private static final String WINDOW_TITLE = "LAN Messenger";
    private static final double DEFAULT_WIDTH = 450;
    private static final double DEFAULT_HEIGHT = 550;
    private static final double MIN_WIDTH = 400;
    private static final double MIN_HEIGHT = 500;

    @Override
    public void start(Stage primaryStage) {
        StackPane root = new StackPane();
        root.getStyleClass().add("main-container");

        Scene scene = new Scene(root, DEFAULT_WIDTH, DEFAULT_HEIGHT);
        URL stylesheet = ClientApp.class.getResource(STYLESHEET_PATH);
        if (stylesheet != null) {
            scene.getStylesheets().add(stylesheet.toExternalForm());
        }

        primaryStage.setTitle(WINDOW_TITLE);
        primaryStage.setScene(scene);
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
