package com.israelnp.sensor.device.management.domain.respository;

import com.israelnp.sensor.device.management.domain.model.Sensor;
import com.israelnp.sensor.device.management.domain.model.SensorId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorRepository extends  JpaRepository<Sensor, SensorId> {
}
