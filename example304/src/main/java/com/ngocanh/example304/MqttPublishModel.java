package com.ngocanh.example304;

public class MqttPublishModel {
    private String topic;
    private String message;
    private boolean retained;
    private int qos;

    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public boolean isRetained() { return retained; }
    public void setRetained(boolean retained) { this.retained = retained; }

    public int getQos() { return qos; }
    public void setQos(int qos) { this.qos = qos; }
}
