package com.smartfarming.controller;

import com.smartfarming.dto.SensorReadingDTO;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class WebSocketController {

    @MessageMapping("/sensor-data")
    @SendTo("/topic/sensor-data")
    public SensorReadingDTO handleSensorData(SensorReadingDTO reading) {
        return reading;
    }
}
