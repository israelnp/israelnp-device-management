package com.israelnp.sensor.device.management.api.controller;

import com.israelnp.sensor.device.management.api.model.SensorInput;
import com.israelnp.sensor.device.management.api.model.SensorOutput;
import com.israelnp.sensor.device.management.common.IdGenerator;
import com.israelnp.sensor.device.management.domain.model.Sensor;
import com.israelnp.sensor.device.management.domain.model.SensorId;
import com.israelnp.sensor.device.management.domain.respository.SensorRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sensors")
@AllArgsConstructor
public class SensorController {

    private SensorRepository sensorRepository;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SensorOutput create(@RequestBody SensorInput input){
        Sensor sensor = Sensor.builder()
                .id(new SensorId(IdGenerator.generateTSID()))
                .name(input.getName())
                .ip(input.getIp())
                .location(input.getLocation())
                .protocol(input.getProtocol())
                .model(input.getModel())
                .enabled(false)
                .build();
        sensorRepository.save(sensor);

        return convertToModel(sensor);

    }


    private SensorOutput convertToModel(Sensor sensor) {
        return SensorOutput.builder()
                .id(sensor.getId().getValue())
                .name(sensor.getName())
                .ip(sensor.getIp())
                .location(sensor.getLocation())
                .protocol(sensor.getProtocol())
                .model(sensor.getModel())
                .enabled(sensor.getEnabled())
                .build();
    }
}
