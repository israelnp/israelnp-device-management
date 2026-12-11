package com.israelnp.sensor.device.management.api.controller;

import com.israelnp.sensor.device.management.api.model.SensorInput;
import com.israelnp.sensor.device.management.api.model.SensorOutput;
import com.israelnp.sensor.device.management.common.IdGenerator;
import com.israelnp.sensor.device.management.domain.model.Sensor;
import com.israelnp.sensor.device.management.domain.model.SensorId;
import com.israelnp.sensor.device.management.domain.respository.SensorRepository;
import io.hypersistence.tsid.TSID;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/sensors")
@AllArgsConstructor
public class SensorController {

    private SensorRepository sensorRepository;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SensorOutput createSensor(@RequestBody SensorInput input){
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
    @GetMapping("/{sensorId}")
    @ResponseStatus(HttpStatus.OK)
    public SensorOutput getOneSensor(@PathVariable("sensorId") TSID id) {
        Sensor sensor = sensorRepository.findById(new SensorId(id))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sensor not found"));
        return convertToModel(sensor);
    }

    @GetMapping
    Page<SensorOutput> searchSensor(@PageableDefault Pageable pageable) {
        return sensorRepository.findAll(pageable)
                .map(this::convertToModel);
    }

    @PutMapping("/{sensorId}")
    public SensorOutput updateSensor(@PathVariable("sensorId") TSID id, @RequestBody SensorInput input) {
        Sensor sensor = sensorRepository.findById(new SensorId(id))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sensor not found"));
        sensor.setName(input.getName());
        sensor.setIp(input.getIp());
        sensor.setLocation(input.getLocation());
        sensor.setProtocol(input.getProtocol());
        sensor.setModel(input.getModel());
        sensorRepository.save(sensor);
        return convertToModel(sensor);
    }

    @PutMapping("/{sensorId}/enable")
    public SensorOutput enableSensor(@PathVariable("sensorId") TSID id) {
        Sensor sensor = sensorRepository.findById(new SensorId(id))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sensor not found"));
        sensor.setEnabled(true);
        sensorRepository.save(sensor);
        return convertToModel(sensor);
    }

    @PutMapping("/{sensorId}/disable")
    public SensorOutput disableSensor(@PathVariable("sensorId") TSID id) {
        Sensor sensor = sensorRepository.findById(new SensorId(id))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sensor not found"));
        sensor.setEnabled(false);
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
