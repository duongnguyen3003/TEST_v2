package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class DateDisplay extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        // Since FXML is in view/ package and DateDisplay is in root
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DateView.fxml"));
        if (loader.getLocation() == null) {
             // Try relative path if absolute fails
             loader = new FXMLLoader(getClass().getResource("../view/DateView.fxml"));
        }
        Parent root = loader.load();
        
        primaryStage.setTitle("Date Display GUI 2 - JavaFX");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
