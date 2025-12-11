package com.smartfarming.config;

import com.smartfarming.model.Farm;
import com.smartfarming.model.Sensor;
import com.smartfarming.model.SensorType;
import com.smartfarming.repository.FarmRepository;
import com.smartfarming.repository.SensorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(FarmRepository farmRepository, SensorRepository sensorRepository) {
        return args -> {
            // Create sample farms
            Farm farm1 = new Farm();
            farm1.setName("Green Valley Farm");
            farm1.setLocation("Valley Area, Countryside");
            farm1.setSize(50.5);
            farm1.setDescription("Organic vegetable farm");
            farm1 = farmRepository.save(farm1);

            Farm farm2 = new Farm();
            farm2.setName("Sunny Fields");
            farm2.setLocation("Plains Region");
            farm2.setSize(120.0);
            farm2.setDescription("Wheat and grain production");
            farm2 = farmRepository.save(farm2);

            // Create sample sensors for farm1
            Sensor tempSensor1 = createSensor("Temperature 1", SensorType.TEMPERATURE, "Field A", farm1);
            Sensor humiditySensor1 = createSensor("Humidity 1", SensorType.HUMIDITY, "Greenhouse 1", farm1);
            Sensor soilSensor1 = createSensor("Soil Moisture 1", SensorType.SOIL_MOISTURE, "Field B", farm1);

            // Create sample sensors for farm2
            Sensor tempSensor2 = createSensor("Temperature 2", SensorType.TEMPERATURE, "West Field", farm2);
            Sensor lightSensor2 = createSensor("Light 1", SensorType.LIGHT, "Greenhouse 2", farm2);

            // Save all sensors
            sensorRepository.saveAll(Arrays.asList(
                tempSensor1, humiditySensor1, soilSensor1,
                tempSensor2, lightSensor2
            ));
        };
    }

    private Sensor createSensor(String name, SensorType type, String location, Farm farm) {
        Sensor sensor = new Sensor();
        sensor.setName(name);
        sensor.setType(type);
        sensor.setLocation(location);
        sensor.setFarm(farm);
        sensor.setStatus("ACTIVE");
        return sensor;
    }
}
