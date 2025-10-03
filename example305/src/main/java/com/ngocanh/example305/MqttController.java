package com.ngocanh.example305;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mqtt")
public class MqttController {

    @Autowired
    private MqttPublisherService publisherService;

    @GetMapping("/publish")
    public String publish(@RequestParam String message) {
        publisherService.publish(message);
        return "Published: " + message;
    }
}
