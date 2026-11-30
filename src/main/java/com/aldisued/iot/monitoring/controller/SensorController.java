package com.aldisued.iot.monitoring.controller;

import com.aldisued.iot.monitoring.dto.SensorDto;
import com.aldisued.iot.monitoring.dto.response.SensorResponseDto;
import com.aldisued.iot.monitoring.service.SensorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sensors")
public class SensorController {

    private final SensorService sensorService;

    public SensorController(SensorService sensorService) {
        this.sensorService = sensorService;
    }

    @Operation(
            summary = "Register a new sensor",
            description = "Validates and registers a new sensor in the monitoring system. Sensor names must be unique."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Sensor successfully created"),
            @ApiResponse(responseCode = "400", description = "Invalid sensor data"),
            @ApiResponse(responseCode = "409", description = "A sensor with the same name already exists")
    })
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public SensorResponseDto saveSensor(@Valid @RequestBody SensorDto sensorDto) {
        return SensorResponseDto.from(sensorService.saveSensor(sensorDto));
    }
}
