package ca.claytonforbes.covidsim;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Person {

    private Circle circle;

    private double dx;
    private double dy;

    private HealthStatus status;

    private int infectedTicks = 0;

    private static final double SIZE = 5;

    public Person(double x, double y, HealthStatus status) {

        this.status = status;

        circle = new Circle(x, y, SIZE);

        dx = Math.random() * 4 - 2;
        dy = Math.random() * 4 - 2;

        if(dx == 0) dx = 1;
        if(dy == 0) dy = 1;

        updateColor();
    }

    public void move(double width, double height) {

        circle.setCenterX(circle.getCenterX() + dx);
        circle.setCenterY(circle.getCenterY() + dy);

        if(circle.getCenterX() <= SIZE ||
           circle.getCenterX() >= width - SIZE) {
            dx *= -1;
        }

        if(circle.getCenterY() <= SIZE ||
           circle.getCenterY() >= height - SIZE) {
            dy *= -1;
        }

        if(status == HealthStatus.INFECTED) {

            infectedTicks++;

            if(infectedTicks > 1000) {

                status = HealthStatus.RECOVERED;
                updateColor();
            }
        }
    }

    public void infect() {

        if(status == HealthStatus.INFECTED ||
           status == HealthStatus.RECOVERED)
            return;

        double chance = switch(status) {

            case UNVACCINATED -> 0.80;
            case ONE_DOSE -> 0.40;
            case TWO_DOSE -> 0.10;
            case NATURAL_IMMUNITY -> 0.10;
            default -> 0;
        };

        if(Math.random() < chance) {

            status = HealthStatus.INFECTED;
            infectedTicks = 0;
            updateColor();
        }
    }

    public void updateColor() {

        switch(status) {

            case INFECTED ->
                circle.setFill(Color.RED);

            case UNVACCINATED ->
                circle.setFill(Color.DODGERBLUE);

            case ONE_DOSE ->
                circle.setFill(Color.CYAN);

            case TWO_DOSE ->
                circle.setFill(Color.GOLD);

            case NATURAL_IMMUNITY ->
                circle.setFill(Color.LIMEGREEN);

            case RECOVERED ->
                circle.setFill(Color.DARKGREEN);
        }
    }

    public Circle getCircle() {
        return circle;
    }

    public HealthStatus getStatus() {
        return status;
    }
}