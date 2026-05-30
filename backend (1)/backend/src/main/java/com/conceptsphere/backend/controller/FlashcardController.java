package com.conceptsphere.backend.controller;

import com.conceptsphere.backend.model.Flashcard;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/flashcards")
@CrossOrigin("http://localhost:3000")
public class FlashcardController {

    @PostMapping("/generate")
    public List<Flashcard> generate(@RequestBody Map<String, Object> body) {
        String topic = (String) body.getOrDefault("topic", "ConceptSphere basics");
        int count = 6;
        try {
            Number n = (Number) body.getOrDefault("count", 6);
            count = Math.max(1, Math.min(12, n.intValue()));
        } catch (Exception ignored) {
        }

        String normalized = topic.trim();
        if (normalized.isBlank()) {
            normalized = "data structures";
        }

        Map<String, List<Flashcard>> topicLibrary = new LinkedHashMap<>();
        topicLibrary.put("stack", Arrays.asList(
                new Flashcard("What is a stack?", "A stack is a LIFO data structure where elements are added and removed from the top."),
                new Flashcard("What does LIFO mean?", "LIFO stands for Last In, First Out: the last element pushed is the first one popped."),
                new Flashcard("When is a stack used?", "Stacks are used for undo history, expression evaluation, recursion, and call stacks.")));
        topicLibrary.put("queue", Arrays.asList(
                new Flashcard("What is a queue?", "A queue is a FIFO data structure that adds elements at the tail and removes them from the head."),
                new Flashcard("What does FIFO mean?", "FIFO means First In, First Out: the first element enqueued is the first one dequeued."),
                new Flashcard("Where are queues used?", "Queues are used in scheduling, buffering, breadth-first search, and task processing.")));
        topicLibrary.put("graph", Arrays.asList(
                new Flashcard("What is a graph?", "A graph is a collection of nodes connected by edges, and it can be directed or undirected."),
                new Flashcard("What are the two main graph types?", "A graph can be directed, where edges have direction, or undirected, where they do not."),
                new Flashcard("What is a vertex in a graph?", "A vertex is a node in a graph, and an edge is a connection between two vertices.")));
        topicLibrary.put("matrix", Arrays.asList(
                new Flashcard("What is a matrix?", "A matrix is a rectangular array of numbers arranged in rows and columns."),
                new Flashcard("What is a row and a column?", "A row runs horizontally and a column runs vertically in a matrix."),
                new Flashcard("How is matrix size described?", "Matrix size is described using the number of rows and columns, such as 3x3 or 2x4.")));
        topicLibrary.put("hcf", Arrays.asList(
                new Flashcard("What is HCF?", "HCF stands for Highest Common Factor, the largest number dividing two integers evenly."),
                new Flashcard("How do you find HCF?", "HCF is found by comparing the factors of each number and choosing the greatest common one."),
                new Flashcard("Why is HCF useful?", "HCF is useful for simplifying fractions and solving problems with shared divisors.")));

        List<Flashcard> output = new ArrayList<>();
        String[] parts = normalized.split("[,;\\n]");

        for (String part : parts) {
            String topicTerm = part.trim();
            String lowerTerm = topicTerm.toLowerCase();
            if (topicTerm.isBlank() || output.size() >= count) {
                continue;
            }

            boolean matched = false;
            for (Map.Entry<String, List<Flashcard>> entry : topicLibrary.entrySet()) {
                if (lowerTerm.contains(entry.getKey())) {
                    for (Flashcard card : entry.getValue()) {
                        if (output.size() >= count) {
                            break;
                        }
                        output.add(new Flashcard(card.getQuestion(), card.getAnswer()));
                    }
                    matched = true;
                    break;
                }
            }

            if (!matched && output.size() < count) {
                output.add(new Flashcard("What is " + topicTerm + "?", topicTerm + " is a concept that can be clearly defined and explained with one strong sentence."));
                if (output.size() < count) {
                    output.add(new Flashcard("Why is " + topicTerm + " important?", "Understanding " + topicTerm + " helps you solve problems more effectively and apply the core idea correctly."));
                }
                if (output.size() < count) {
                    output.add(new Flashcard("How is " + topicTerm + " used?", "It is typically used in examples, algorithms, or exercises that demonstrate the key behavior of " + topicTerm + "."));
                }
            }
        }

        List<String> templates = Arrays.asList(
                "What are the main characteristics of %s?",
                "How does %s behave in practice?",
                "Which problem does %s help solve?",
                "What is a real-world example of %s?",
                "How do you describe %s in one sentence?"
        );

        int templateIndex = 0;
        while (output.size() < count) {
            String question = String.format(templates.get(templateIndex % templates.size()), normalized);
            String answer = "" + normalized + " is a core concept that focuses on the key idea and how it is used in practice.";
            output.add(new Flashcard(question, answer));
            templateIndex++;
        }

        if (output.size() > count) {
            output = output.subList(0, count);
        }

        return output;
    }
}
