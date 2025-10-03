package com.ngocanh.example304;

import org.eclipse.paho.client.mqttv3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

@Service
public class MqttService {
    @Value("${mqtt.broker}")
    private String broker;

    @Value("${mqtt.clientId}")
    private String clientId;

    private MqttClient client;

    private void ensureConnected() throws MqttException {
        if (client == null || !client.isConnected()) {
            client = new MqttClient(broker, clientId + "-" + System.currentTimeMillis());
            MqttConnectOptions opts = new MqttConnectOptions();
            opts.setAutomaticReconnect(true);
            opts.setCleanSession(true);
            client.connect(opts);
        }
    }

    public void publish(MqttPublishModel model) throws MqttException {
        ensureConnected();
        MqttMessage msg = new MqttMessage(model.getMessage().getBytes());
        msg.setQos(model.getQos());
        msg.setRetained(model.isRetained());
        client.publish(model.getTopic(), msg);
    }

    public String subscribeOnce(String topic, long waitMillis) throws Exception {
        ensureConnected();
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(1);

        IMqttMessageListener listener = (t, m) -> queue.offer(new String(m.getPayload()));
        client.subscribe(topic, listener);

        String result = queue.poll(waitMillis, TimeUnit.MILLISECONDS);

        client.unsubscribe(topic);
        return result;
    }
}
