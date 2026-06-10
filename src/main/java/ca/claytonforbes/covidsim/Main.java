package ca.claytonforbes.covidsim;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        Scene scene =
                new Scene(
                        new SimulationPane(),
                        1200,
                        800
                );

        stage.setTitle(
                "COVID Transmission Simulator");

        stage.setScene(scene);

        stage.show();
    }

    public static void main(String[] args) {

        launch(args);
    }
}