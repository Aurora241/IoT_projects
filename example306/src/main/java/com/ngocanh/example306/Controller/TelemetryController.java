package com.ngocanh.example306.Controller;

import com.ngocanh.example306.Model.Telemetry;
import com.ngocanh.example306.Repository.TelemetryRepository;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/telemetry")
@CrossOrigin(origins = "http://localhost:3000")  

public class TelemetryController {

    @Autowired
    private TelemetryRepository telemetryRepository;

    @GetMapping("/{deviceId}")
    public List<Telemetry> getByDevice(@PathVariable Long deviceId) {
        return telemetryRepository.findByDeviceId(deviceId);
    }


@PostMapping("/{deviceId}")
public Telemetry addTelemetry(@PathVariable Long deviceId,
                              @RequestBody PayloadRequest request) {
    Telemetry t = new Telemetry();
    t.setDeviceId(deviceId);
    t.setPayload(request.getPayload().trim()); // chỉ lấy "25"
    t.setTimestamp(LocalDateTime.now());
    return telemetryRepository.save(t);
}

// DTO để map JSON
public static class PayloadRequest {
    private String payload;

    public String getPayload() { return payload; }
    public void setPayload(String payload) { this.payload = payload; }
}

// Class nested hoặc riêng

}
