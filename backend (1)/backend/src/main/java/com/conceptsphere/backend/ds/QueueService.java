package com.conceptsphere.backend.ds;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class QueueService {

    private Queue<Integer> queue = new LinkedList<>();
    private List<String> logs = new ArrayList<>();

    // ENQUEUE
    public String enqueue(int value) {

        queue.add(value);

        logs.add("ENQUEUE " + value +
                " → Front: " + queue.peek() +
                ", Rear: " + getRear() +
                ", Size: " + queue.size());

        return "Enqueued " + value;
    }

    // DEQUEUE
    public String dequeue() {

        if (queue.isEmpty()) {
            logs.add("DEQUEUE attempted but Queue Underflow");
            return "Error: Queue Underflow";
        }

        int removed = queue.poll();

        logs.add("DEQUEUE " + removed +
                " → New Front: " + (queue.peek() == null ? "None" : queue.peek()) +
                ", Size: " + queue.size());

        return "Dequeued: " + removed;
    }

    // FRONT
    public String front() {

        if (queue.isEmpty()) {
            logs.add("FRONT checked but Queue is Empty");
            return "Error: Queue Empty";
        }

        logs.add("FRONT checked → " + queue.peek());
        return "Front: " + queue.peek();
    }

    // CLEAR
    public String clear() {
        queue.clear();
        logs.add("Queue cleared");
        return "Queue Cleared";
    }

    public Queue<Integer> getQueue() {
        return queue;
    }

    public List<String> getLogs() {
        return logs;
    }

    private Integer getRear() {
        if (queue.isEmpty()) return null;
        return ((LinkedList<Integer>) queue).getLast();
    }
}