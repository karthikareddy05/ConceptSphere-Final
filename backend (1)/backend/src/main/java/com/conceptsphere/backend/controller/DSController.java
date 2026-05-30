package com.conceptsphere.backend.controller;

import org.springframework.web.bind.annotation.*;
import com.conceptsphere.backend.ds.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/ds")
@CrossOrigin("http://localhost:3000")
public class DSController {

    private final StackService stackService;
    private final QueueService queueService;

    public DSController(StackService stackService,
                        QueueService queueService){
        this.stackService=stackService;
        this.queueService=queueService;
    }

    @PostMapping("/stack/push")
    public Object push(@RequestParam int value){
        Map<String, Object> response = new HashMap<>();
        response.put("message", stackService.push(value));
        response.put("stack", stackService.getStack());
        response.put("logs", stackService.getLogs());
        return response;
    }

    @PostMapping("/stack/pop")
    public Object pop(){
        Map<String, Object> response = new HashMap<>();
        response.put("message", stackService.pop());
        response.put("stack", stackService.getStack());
        response.put("logs", stackService.getLogs());
        return response;
    }

    @PostMapping("/queue/enqueue")
    public Object enqueue(@RequestParam int value){
        return queueService.enqueue(value);
    }

    @PostMapping("/queue/dequeue")
    public Object dequeue(){
        return queueService.dequeue();
    }
}
