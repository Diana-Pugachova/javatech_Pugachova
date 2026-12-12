package lab04;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.time.LocalTime;

public class ClockApp extends Application {

    private static final double WIDTH = 400;
    private static final double HEIGHT = 400;
    private static final double CENTER_X = WIDTH / 2;
    private static final double CENTER_Y = HEIGHT / 2;
    private static final double RADIUS = 150;

    private final Line hourHand = new Line();
    private final Line minuteHand = new Line();
    private final Line secondHand = new Line();

    @Override
    public void start(Stage primaryStage) {
        Pane root = new Pane();

        // Циферблат
        Circle clockFace = new Circle(CENTER_X, CENTER_Y, RADIUS);
        clockFace.setFill(Color.WHITE);
        clockFace.setStroke(Color.BLACK);
        clockFace.setStrokeWidth(3);
        root.getChildren().add(clockFace);

        // Поділки та цифри від 1 до 12
        for (int i = 1; i <= 12; i++) {
            double angle = Math.toRadians(i * 30 - 90);
            double textX = CENTER_X + (RADIUS - 25) * Math.cos(angle) - 7;
            double textY = CENTER_Y + (RADIUS - 25) * Math.sin(angle) + 5;

            Text number = new Text(textX, textY, String.valueOf(i));
            number.setFont(Font.font(16));
            root.getChildren().add(number);
        }

        // Налаштування стилю стрілок
        hourHand.setStroke(Color.BLACK);
        hourHand.setStrokeWidth(6);

        minuteHand.setStroke(Color.DARKBLUE);
        minuteHand.setStrokeWidth(4);

        secondHand.setStroke(Color.RED);
        secondHand.setStrokeWidth(2);

        // Центральна точка кріплення стрілок
        Circle centerDot = new Circle(CENTER_X, CENTER_Y, 6, Color.BLACK);

        root.getChildren().addAll(hourHand, minuteHand, secondHand, centerDot);

        // Початкове оновлення часу та запуск таймера щосекунди
        updateClock();
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> updateClock()));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        Scene scene = new Scene(root, WIDTH, HEIGHT);
        primaryStage.setTitle("Годинник зі стрілками — Варіант 14");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void updateClock() {
        LocalTime now = LocalTime.now();
        int hours = now.getHour() % 12;
        int minutes = now.getMinute();
        int seconds = now.getSecond();

        // Кути повороту кожної стрілки (у радіанах, 0° — на 12 годин)
        double secondAngle = Math.toRadians(seconds * 6 - 90);
        double minuteAngle = Math.toRadians((minutes + seconds / 60.0) * 6 - 90);
        double hourAngle = Math.toRadians((hours + minutes / 60.0) * 30 - 90);

        setHandCoordinates(secondHand, secondAngle, RADIUS * 0.85);
        setHandCoordinates(minuteHand, minuteAngle, RADIUS * 0.70);
        setHandCoordinates(hourHand, hourAngle, RADIUS * 0.50);
    }

    private void setHandCoordinates(Line hand, double angle, double length) {
        hand.setStartX(CENTER_X);
        hand.setStartY(CENTER_Y);
        hand.setEndX(CENTER_X + length * Math.cos(angle));
        hand.setEndY(CENTER_Y + length * Math.sin(angle));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
