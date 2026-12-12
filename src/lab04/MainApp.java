package lab04;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;
import java.net.URL;
public class MainApp extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("Приклад з відео");
        URL mediaUrl = getClass().getResource("/video.mp4");
        if (mediaUrl == null) {
            System.err.println("Не вдалося отримати URL відеофайлу.");
            return;
        }
        Media media = new Media(mediaUrl.toString());
        MediaPlayer mediaPlayer = new MediaPlayer(media);
        MediaView mediaView = new MediaView(mediaPlayer);
        StackPane root = new StackPane(mediaView);
        Scene scene = new Scene(root, 640, 480);
        primaryStage.setScene(scene);
        primaryStage.show();
        mediaPlayer.play();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
