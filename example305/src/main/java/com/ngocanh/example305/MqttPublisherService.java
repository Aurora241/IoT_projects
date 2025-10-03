package com.ngocanh.example305;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
public class MqttPublisherService {

    @Autowired
    private MessageChannel mqttOutboundChannel;

    public void publish(String payload) {
        mqttOutboundChannel.send(MessageBuilder.withPayload(payload).build());
    }
}
