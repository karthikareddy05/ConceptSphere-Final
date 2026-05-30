package com.conceptsphere.backend.model;

import java.util.List;

public class GraphResponse {
    private List<Point> points;
    private List<String> steps;

    public GraphResponse() {
    }

    public GraphResponse(List<Point> points, List<String> steps) {
        this.points = points;
        this.steps = steps;
    }

    public List<Point> getPoints() {
        return points;
    }

    public void setPoints(List<Point> points) {
        this.points = points;
    }

    public List<String> getSteps() {
        return steps;
    }

    public void setSteps(List<String> steps) {
        this.steps = steps;
    }
}
