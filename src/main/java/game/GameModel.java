package game;

import javafx.beans.property.*;

public class GameModel {
    private final DoubleProperty centerX = new SimpleDoubleProperty(300);
    private final DoubleProperty centerY = new SimpleDoubleProperty(300);
    private final IntegerProperty score = new SimpleIntegerProperty(0);
    private final BooleanProperty gameActive = new SimpleBooleanProperty(true);

    private double dx = 2;
    private double dy = 2;

    public DoubleProperty centerXProperty() { return centerX; }
    public DoubleProperty centerYProperty() { return centerY; }
    public IntegerProperty scoreProperty() { return score; }
    public BooleanProperty gameActiveProperty() { return gameActive; }

    public double getDx() { return dx; }
    public double getDy() { return dy; }
    public void setDx(double dx) { this.dx = dx; }
    public void setDy(double dy) { this.dy = dy; }

    public void move(double width, double height, double radius) {
        if (!gameActive.get()) return;

        double newX = centerX.get() + dx;
        double newY = centerY.get() + dy;

        if (newX - radius < 0) {
            newX = radius;
            dx = -dx;
        } else if (newX + radius > width) {
            newX = width - radius;
            dx = -dx;
        }

        if (newY - radius < 0) {
            newY = radius;
            dy = -dy;
        } else if (newY + radius > height) {
            newY = height - radius;
            dy = -dy;
        }

        centerX.set(newX);
        centerY.set(newY);
    }

    public void addScore() {
        score.set(score.get() + 1);
    }

    public void togglePause() {
        gameActive.set(!gameActive.get());
    }
}