package com.conceptsphere.backend.controller;

import com.conceptsphere.backend.ds.QueueService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/queue")
@CrossOrigin
public class QueueController {

    private final QueueService queueService;

    public QueueController(QueueService queueService) {
        this.queueService = queueService;
    }

    @PostMapping("/enqueue/{value}")
    public Map<String, Object> enqueue(@PathVariable int value) {

        Map<String, Object> response = new HashMap<>();
        response.put("message", queueService.enqueue(value));
        response.put("queue", queueService.getQueue());
        response.put("logs", queueService.getLogs());

        return response;
    }

    @DeleteMapping("/dequeue")
    public Map<String, Object> dequeue() {

        Map<String, Object> response = new HashMap<>();
        response.put("message", queueService.dequeue());
        response.put("queue", queueService.getQueue());
        response.put("logs", queueService.getLogs());

        return response;
    }

    @GetMapping("/front")
    public Map<String, Object> front() {

        Map<String, Object> response = new HashMap<>();
        response.put("message", queueService.front());
        response.put("queue", queueService.getQueue());
        response.put("logs", queueService.getLogs());

        return response;
    }

    @DeleteMapping("/clear")
    public Map<String, Object> clear() {

        Map<String, Object> response = new HashMap<>();
        response.put("message", queueService.clear());
        response.put("queue", queueService.getQueue());
        response.put("logs", queueService.getLogs());

        return response;
    }
}
