package com.conceptsphere.backend.ds;

import org.springframework.stereotype.Service;
import java.util.*;

@Service   // 🔥 THIS IS IMPORTANT
public class StackService {

    private Stack<Integer> stack = new Stack<>();
    private List<String> logs = new ArrayList<>();

    public String push(int value) {
        stack.push(value);
        logs.add("PUSH " + value + " → Size: " + stack.size());
        return "Pushed " + value;
    }

    public String pop() {
        if (stack.isEmpty()) {
            logs.add("POP attempted but Stack Underflow");
            return "Error: Stack Underflow";
        }

        int removed = stack.pop();
        logs.add("POP " + removed + " → Size: " + stack.size());
        return "Popped: " + removed;
    }

    public String peek() {
        if (stack.isEmpty())
            return "Error: Stack Empty";

        return "Top: " + stack.peek();
    }

    public Stack<Integer> getStack() {
        return stack;
    }

    public List<String> getLogs() {
        return logs;
    }

    public void clear() {
        stack.clear();
        logs.clear();
    }
}