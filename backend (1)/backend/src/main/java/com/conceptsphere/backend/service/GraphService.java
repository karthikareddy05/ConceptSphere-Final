package com.conceptsphere.backend.service;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class GraphService {

    public List<Map<String, Object>> generatePoints(String equation) {

        List<Map<String, Object>> results = new ArrayList<>();

        for (int x = -5; x <= 5; x++) {

            try {
                Expression expression = new ExpressionBuilder(equation)
                        .variable("x")
                        .build()
                        .setVariable("x", x);

                double y = expression.evaluate();

                Map<String, Object> step = new HashMap<>();
                step.put("x", x);
                step.put("y", y);
                step.put("description", "For x = " + x + ", y = " + equation + " = " + y);

                results.add(step);

            } catch (Exception e) {
                throw new RuntimeException("Invalid Equation");
            }
        }

        return results;
    }
}
