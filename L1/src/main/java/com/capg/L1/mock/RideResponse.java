package com.capg.L1.mock;

import java.util.List;

public class RideResponse {
    private int totalride;
    private double totalfair;
    private List<RideModel> rides;

    public RideResponse(int totalride, double totalfair, List<RideModel> rides)
    {
        this.totalride=totalride;
        this.totalfair=totalfair;
        this.rides=rides;

    }

    public int getTotalride() {
        return totalride;
    }

    public void setTotalride(int totalride) {
        this.totalride = totalride;
    }

    public double getTotalfair() {
        return totalfair;
    }

    public void setTotalfair(double totalfair) {
        this.totalfair = totalfair;
    }

    public List<RideModel> getRides() {
        return rides;
    }

    public void setRides(List<RideModel> rides) {
        this.rides = rides;
    }

    
}
