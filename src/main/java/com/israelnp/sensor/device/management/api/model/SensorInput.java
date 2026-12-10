package com.israelnp.sensor.device.management.api.model;

import lombok.Getter;

@Getter
public class SensorInput {

    private String name;
    private String ip;
    private String location;
    private String protocol;
    private String model;
    private Boolean enabled;
}
