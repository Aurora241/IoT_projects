package com.ngocanh.example304;

import org.eclipse.paho.client.mqttv3.MqttException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/mqtt")
public class MqttController {
    @Autowired
    private MqttService mqttService;

    @PostMapping("/publish")
    public Map<String, Object> publish(@RequestBody MqttPublishModel model) throws MqttException {
        mqttService.publish(model);
        Map<String, Object> resp = new HashMap<>();
        resp.put("topic", model.getTopic());
        resp.put("message", model.getMessage());
        resp.put("qos", model.getQos());
        resp.put("retained", model.isRetained());
        return resp;
    }

    @GetMapping("/subscribe")
    public Map<String, Object> subscribe(
            @RequestParam String topic,
            @RequestParam(name = "wait_millis", defaultValue = "5000") long waitMillis
    ) throws Exception {
        String message = mqttService.subscribeOnce(topic, waitMillis);
        Map<String, Object> resp = new HashMap<>();
        resp.put("topic", topic);
        resp.put("message", message != null ? message : "timeout");
        resp.put("wait_millis", waitMillis);
        return resp;
    }
}
