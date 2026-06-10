package ca.claytonforbes.covidsim;

import javafx.animation.AnimationTimer;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;

public class SimulationPane extends BorderPane {

    private final Pane simulationArea = new Pane();

    private final List<Person> people = new ArrayList<>();

    private final Label infectedLabel =
            new Label();

    private final Label recoveredLabel =
            new Label();

    private final Label healthyLabel =
            new Label();

    private final int WIDTH = 900;
    private final int HEIGHT = 700;

    public SimulationPane() {

        simulationArea.setPrefSize(WIDTH, HEIGHT);

        createPopulation();

        VBox stats = new VBox(
                10,
                infectedLabel,
                recoveredLabel,
                healthyLabel
        );

        stats.setPadding(new Insets(15));

        setCenter(simulationArea);
        setRight(stats);

        startSimulation();
    }

    private void createPopulation() {

        Person infected =
                new Person(
                        200,
                        200,
                        HealthStatus.INFECTED);

        people.add(infected);

        simulationArea
                .getChildren()
                .add(infected.getCircle());

        for(int i = 1; i < 100; i++) {

            HealthStatus status;

            double r = Math.random();

            if(r < 0.5)
                status = HealthStatus.UNVACCINATED;
            else if(r < 0.7)
                status = HealthStatus.ONE_DOSE;
            else if(r < 0.9)
                status = HealthStatus.TWO_DOSE;
            else
                status = HealthStatus.NATURAL_IMMUNITY;

            Person person =
                    new Person(
                            Math.random()*WIDTH,
                            Math.random()*HEIGHT,
                            status);

            people.add(person);

            simulationArea
                    .getChildren()
                    .add(person.getCircle());
        }
    }

    private void startSimulation() {

        AnimationTimer timer =
                new AnimationTimer() {

            @Override
            public void handle(long now) {

                for(Person p : people) {

                    p.move(WIDTH, HEIGHT);
                }

                checkCollisions();

                updateStats();
            }
        };

        timer.start();
    }

    private void checkCollisions() {

        for(int i = 0; i < people.size(); i++) {

            for(int j = i + 1;
                j < people.size();
                j++) {

                Person p1 = people.get(i);
                Person p2 = people.get(j);

                double dx =
                        p1.getCircle().getCenterX()
                        -
                        p2.getCircle().getCenterX();

                double dy =
                        p1.getCircle().getCenterY()
                        -
                        p2.getCircle().getCenterY();

                double distance =
                        Math.sqrt(dx*dx + dy*dy);

                if(distance < 10) {

                    if(p1.getStatus() ==
                            HealthStatus.INFECTED)
                        p2.infect();

                    if(p2.getStatus() ==
                            HealthStatus.INFECTED)
                        p1.infect();
                }
            }
        }
    }

    private void updateStats() {

        int infected = 0;
        int recovered = 0;

        for(Person p : people) {

            if(p.getStatus() ==
                    HealthStatus.INFECTED)
                infected++;

            if(p.getStatus() ==
                    HealthStatus.RECOVERED)
                recovered++;
        }

        int healthy =
                people.size()
                - infected
                - recovered;

        infectedLabel.setText(
                "🦠 Infected: " + infected);

        recoveredLabel.setText(
                "💚 Recovered: " + recovered);

        healthyLabel.setText(
                "🙂 Healthy: " + healthy);
    }
}