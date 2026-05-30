package com.conceptsphere.backend.controller;

import com.conceptsphere.backend.model.HcfRequest;
import com.conceptsphere.backend.model.HcfResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/hcf")
@CrossOrigin
public class HcfController {

    @PostMapping
    public ResponseEntity<HcfResponse> calculateHcf(@RequestBody HcfRequest request) {

        List<Integer> numbers = request.getNumbers();

        if (numbers == null || numbers.size() < 2 || numbers.size() > 3) {
            return ResponseEntity.badRequest()
                    .body(new HcfResponse("Enter 2 or 3 numbers only", null, null));
        }

        List<String> steps = new ArrayList<>();

        int result = numbers.get(0);

        for (int i = 1; i < numbers.size(); i++) {
            result = gcdWithSteps(result, numbers.get(i), steps);
        }

        return ResponseEntity.ok(
                new HcfResponse("Success", result, steps)
        );
    }

    private int gcdWithSteps(int a, int b, List<String> steps) {

        steps.add("Finding HCF of " + a + " and " + b);

        while (b != 0) {
            int q = a / b;
            int r = a % b;

            steps.add(a + " = " + b + " × " + q + " + " + r);

            a = b;
            b = r;
        }

        steps.add("HCF = " + a);
        return a;
    }
}

