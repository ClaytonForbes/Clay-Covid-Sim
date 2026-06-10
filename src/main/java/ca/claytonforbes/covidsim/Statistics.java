package ca.claytonforbes.covidsim;

public class Statistics {

    private int infected;
    private int recovered;
    private int healthy;

    public int getInfected() {
        return infected;
    }

    public int getRecovered() {
        return recovered;
    }

    public int getHealthy() {
        return healthy;
    }

    public void setInfected(int infected) {
        this.infected = infected;
    }

    public void setRecovered(int recovered) {
        this.recovered = recovered;
    }

    public void setHealthy(int healthy) {
        this.healthy = healthy;
    }
}