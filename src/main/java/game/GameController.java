package game;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import java.util.Timer;
import java.util.TimerTask;

public class GameController {
    @FXML private Pane gamePane;
    @FXML private Circle ball;
    @FXML private Label scoreLabel;
    @FXML private Label statusLabel;

    private GameModel model;
    private Timer timer;

    @FXML
    public void initialize() {
        model = new GameModel();

        ball.centerXProperty().bind(model.centerXProperty());
        ball.centerYProperty().bind(model.centerYProperty());
        scoreLabel.textProperty().bind(model.scoreProperty().asString("Счёт: %d"));
        statusLabel.setText("Игра: активна");

        timer = new Timer(true);
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                javafx.application.Platform.runLater(() -> {
                    if (gamePane.getWidth() > 0 && gamePane.getHeight() > 0) {
                        model.move(gamePane.getWidth(), gamePane.getHeight(), ball.getRadius());
                    }

                    if (model.gameActiveProperty().get()) {
                        statusLabel.setText("Игра: активна");
                    } else {
                        statusLabel.setText("Игра: на паузе");
                    }
                });
            }
        }, 0, 16);

        gamePane.setOnMouseMoved(this::handleMouseMove);
    }

    @FXML
    private void handleBallClick(MouseEvent event) {
        if (model.gameActiveProperty().get()) {
            model.addScore();
        }
    }

    @FXML
    private void handlePaneClick(MouseEvent event) {
        if (event.getClickCount() == 2) {
            model.togglePause();
        }
    }

    private void handleMouseMove(MouseEvent event) {
        if (!model.gameActiveProperty().get()) return;

        double mouseX = event.getX();
        double mouseY = event.getY();
        double ballX = ball.getCenterX();
        double ballY = ball.getCenterY();
        double distance = Math.hypot(mouseX - ballX, mouseY - ballY);

        if (distance < 100) {
            double angle = Math.atan2(ballY - mouseY, ballX - mouseX);
            double speed = 4;
            model.setDx(Math.cos(angle) * speed);
            model.setDy(Math.sin(angle) * speed);
        }
    }
}