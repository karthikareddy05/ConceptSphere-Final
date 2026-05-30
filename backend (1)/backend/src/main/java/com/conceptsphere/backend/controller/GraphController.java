package com.conceptsphere.backend.controller;

import com.conceptsphere.backend.model.*;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/graph")
@CrossOrigin
public class GraphController {

    @PostMapping
    public GraphResponse plot(@RequestBody GraphRequest request) {

        List<Point> points = new ArrayList<>();
        List<String> steps = new ArrayList<>();

        double xmin = request.getXmin();
        double xmax = request.getXmax();

        steps.add("Generating x values from " + xmin + " to " + xmax);

        for (double x = xmin; x <= xmax; x += 0.5) {

            double y = evaluate(request.getEquation(), x);
            points.add(new Point(x, y));
        }

        steps.add("Substituted x values into equation: " + request.getEquation());
        steps.add("Calculated corresponding y values");
        steps.add("Graph plotted successfully");

        return new GraphResponse(points, steps);
    }

    private double evaluate(String eq, double x) {

        switch (eq.toLowerCase()) {
            case "sin(x)": return Math.sin(x);
            case "cos(x)": return Math.cos(x);
            case "x^2": return x * x;
            case "1/x": return x == 0 ? 0 : 1 / x;
            default: return x;
        }
    }
}