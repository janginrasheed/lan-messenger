package at.fhtw.lanmessenger.client;

import at.fhtw.lanmessenger.network.NetworkException;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.URL;
import java.util.Objects;

public class LoginController {
    private static final int MAX_USERNAME_LENGTH = 30;
    private static final int MIN_PORT = 1;
    private static final int MAX_PORT = 65535;
    private static final String USERNAME_PATTERN = "[a-zA-Z0-9äöüÄÖÜß._-]+";
    private static final double SCENE_WIDTH = 450;
    private static final double SCENE_HEIGHT = 550;
    private static final double FIELD_MAX_WIDTH = 300;

    @FunctionalInterface
    public interface LoginHandler {
        void onLogin(String username, String host, int port) throws NetworkException;
    }

    public record LoginRequest(String username, String host, int port) {
    }

    private final Stage stage;
    private final LoginHandler loginHandler;
    private TextField usernameField;
    private TextField hostField;
    private TextField portField;
    private Label errorLabel;
    private Label statusLabel;

    public LoginController(Stage stage) {
        this(stage, null);
    }

    public LoginController(Stage stage, LoginHandler loginHandler) {
        this.stage = Objects.requireNonNull(stage, "Stage must not be null");
        this.loginHandler = loginHandler;
    }

    public static LoginRequest validateInput(String rawUsername, String rawHost, String rawPortText) {
        String username = rawUsername == null ? "" : rawUsername.trim();
        String host = rawHost == null ? "" : rawHost.trim();
        String portText = rawPortText == null ? "" : rawPortText.trim();

        if (username.isEmpty()) {
            throw new IllegalArgumentException("Please enter a username");
        }
        if (username.length() > MAX_USERNAME_LENGTH) {
            throw new IllegalArgumentException("Username must be at most 30 characters");
        }
        if (!username.matches(USERNAME_PATTERN)) {
            throw new IllegalArgumentException("Username may only contain letters, numbers, '.', '_' or '-'");
        }

        if (host.isEmpty()) {
            throw new IllegalArgumentException("Please enter a server address");
        }
        if (host.matches(".*\\s+.*")) {
            throw new IllegalArgumentException("Server address must not contain spaces");
        }

        if (portText.isEmpty()) {
            throw new IllegalArgumentException("Please enter a port number");
        }

        int port;
        try {
            port = Integer.parseInt(portText);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid port number");
        }

        if (port < MIN_PORT || port > MAX_PORT) {
            throw new IllegalArgumentException("Port must be between 1 and 65535");
        }

        return new LoginRequest(username, host, port);
    }

    public Scene createScene() {
        VBox container = new VBox(20);
        container.getStyleClass().add("login-container");
        container.setAlignment(Pos.CENTER);
        container.setPadding(new Insets(40));

        Label title = new Label("LAN Messenger");
        title.getStyleClass().add("login-title");

        usernameField = createField("", "Enter your username");
        hostField = createField("127.0.0.1", "Server IP address");
        portField = createField("8080", "Server port");

        VBox usernameBox = createInputBox("Username", usernameField);
        VBox hostBox = createInputBox("Server Address", hostField);
        VBox portBox = createInputBox("Port", portField);

        errorLabel = createFeedbackLabel("login-error");
        statusLabel = createFeedbackLabel("login-status");

        Button connectButton = new Button("Connect");
        connectButton.getStyleClass().add("login-button");
        connectButton.setOnAction(e -> handleConnect());

        usernameField.setOnAction(e -> handleConnect());
        hostField.setOnAction(e -> handleConnect());
        portField.setOnAction(e -> handleConnect());

        usernameField.textProperty().addListener((obs, oldVal, newVal) -> clearFeedback());
        hostField.textProperty().addListener((obs, oldVal, newVal) -> clearFeedback());
        portField.textProperty().addListener((obs, oldVal, newVal) -> clearFeedback());

        container.getChildren().addAll(
                title,
                usernameBox,
                hostBox,
                portBox,
                errorLabel,
                statusLabel,
                connectButton
        );

        Scene scene = new Scene(container, SCENE_WIDTH, SCENE_HEIGHT);
        URL stylesheet = LoginController.class.getResource(ClientApp.STYLESHEET_PATH);
        if (stylesheet != null) {
            scene.getStylesheets().add(stylesheet.toExternalForm());
        }

        return scene;
    }

    private TextField createField(String initialText, String promptText) {
        TextField field = new TextField(initialText);
        field.getStyleClass().add("login-field");
        field.setPromptText(promptText);
        field.setMaxWidth(FIELD_MAX_WIDTH);
        return field;
    }

    private VBox createInputBox(String labelText, TextField field) {
        Label label = new Label(labelText);
        label.getStyleClass().add("login-label");

        VBox box = new VBox(8);
        box.setMaxWidth(FIELD_MAX_WIDTH);
        box.getChildren().addAll(label, field);
        return box;
    }

    private Label createFeedbackLabel(String styleClass) {
        Label label = new Label();
        label.getStyleClass().add(styleClass);
        label.setWrapText(true);
        label.setMaxWidth(FIELD_MAX_WIDTH);
        label.setVisible(false);
        label.setManaged(false);
        return label;
    }

    private void handleConnect() {
        LoginRequest request;
        try {
            request = validateInput(usernameField.getText(), hostField.getText(), portField.getText());
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
            return;
        }

        clearFeedback();
        if (loginHandler != null) {
            try {
                loginHandler.onLogin(request.username(), request.host(), request.port());
            } catch (NetworkException e) {
                showError("Failed to connect: " + e.getMessage());
            }
        } else {
            showStatus("Ready to connect as " + request.username() + " to " + request.host() + ":" + request.port());
        }
    }

    private void showError(String message) {
        statusLabel.setVisible(false);
        statusLabel.setManaged(false);
        errorLabel.setText(message);
        errorLabel.setVisible(true);
        errorLabel.setManaged(true);
    }

    private void showStatus(String message) {
        errorLabel.setVisible(false);
        errorLabel.setManaged(false);
        statusLabel.setText(message);
        statusLabel.setVisible(true);
        statusLabel.setManaged(true);
    }

    private void clearFeedback() {
        errorLabel.setText("");
        errorLabel.setVisible(false);
        errorLabel.setManaged(false);
        statusLabel.setText("");
        statusLabel.setVisible(false);
        statusLabel.setManaged(false);
    }

    public Stage getStage() {
        return stage;
    }
}
