package com.aldisued.iot.monitoring.controller;

import com.aldisued.iot.monitoring.dto.SensorReadingDto;
import com.aldisued.iot.monitoring.dto.response.SensorReadingResponseDto;
import com.aldisued.iot.monitoring.service.SensorReadingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sensor-readings")
public class SensorReadingController {

    private final SensorReadingService sensorReadingService;

    public SensorReadingController(SensorReadingService sensorReadingService) {
        this.sensorReadingService = sensorReadingService;
    }

    @Operation(
            summary = "Submit a sensor reading",
            description = "Validates and stores a new reading received from a sensor."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Sensor reading successfully created"),
            @ApiResponse(responseCode = "400", description = "Invalid sensor reading data"),
            @ApiResponse(responseCode = "404", description = "Sensor not found")
    })
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public SensorReadingResponseDto saveSensorReading(@Valid @RequestBody SensorReadingDto sensorReadingDto) {
        return SensorReadingResponseDto.from(sensorReadingService.saveSensorReading(sensorReadingDto));
    }
}
