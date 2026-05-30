package com.conceptsphere.backend.model;

public class GraphRequest {
    private String equation;
    private double xmin;
    private double xmax;

    public GraphRequest() {
    }

    public GraphRequest(String equation, double xmin, double xmax) {
        this.equation = equation;
        this.xmin = xmin;
        this.xmax = xmax;
    }

    public String getEquation() {
        return equation;
    }

    public void setEquation(String equation) {
        this.equation = equation;
    }

    public double getXmin() {
        return xmin;
    }

    public void setXmin(double xmin) {
        this.xmin = xmin;
    }

    public double getXmax() {
        return xmax;
    }

    public void setXmax(double xmax) {
        this.xmax = xmax;
    }
}
