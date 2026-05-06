package com.capg.L1.mock;

public class RideModel {
    private int id;
    private double fare;
    private boolean peaktime;
    private int demand;

    public RideModel(int id, double fare, boolean peaktime, int demand)
    {
        this.id=id;
        this.fare=fare;
        this.peaktime=peaktime;
        this.demand=demand;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }

    public boolean isPeaktime() {
        return peaktime;
    }

    public void setPeaktime(boolean peaktime) {
        this.peaktime = peaktime;
    }

    public int getDemand() {
        return demand;
    }

    public void setDemand(int demand) {
        this.demand = demand;
    }

    
}
