package com.conceptsphere.backend.service;
import org.mariuszgromada.math.mxparser.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class MathService {

    public Map<String, Object> calculateHcf(int a, int b, int c) {

        List<String> steps = new ArrayList<>();

        int first = gcd(a, b, steps, "Step 1");
        int finalHcf = gcd(first, c, steps, "Step 2");

        Map<String, Object> result = new HashMap<>();
        result.put("hcf", finalHcf);
        result.put("steps", steps);

        return result;
    }
    

    public List<double[]> generateGraph(String eq) {

    List<double[]> points = new ArrayList<>();
    Argument x = new Argument("x = 0");
    Expression e = new Expression(eq, x);

    for (double i = -10; i <= 10; i += 0.5) {
        x.setArgumentValue(i);
        points.add(new double[]{i, e.calculate()});
    }

        return points;
   }

    private int gcd(int x, int y, List<String> steps, String label) {
        while (y != 0) {
            int q = x / y;
            int r = x % y;
            steps.add(label + ": " + x + " = " + y + " × " + q + " + " + r);
            x = y;
            y = r;
        }
        return x;
    }
}