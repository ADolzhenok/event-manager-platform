package dev.sorokin.eventmanager.controller;

import dev.sorokin.eventmanager.dto.LocationDto;
import dev.sorokin.eventmanager.service.LocationService;
import dev.sorokin.eventmanager.utils.LocationConverter;
import dev.sorokin.eventmanager.validation.ValidationGroups;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("locations")
@Validated
public class LocationController {

    private final LocationService locationService;

    public LocationController(LocationService locationService){
        this.locationService = locationService;
    }

    @GetMapping
    public ResponseEntity<List<LocationDto>> findAll(){
        return ResponseEntity
                .status(200)
                .body(locationService.findAll().stream()
                        .map(LocationConverter::toDto).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LocationDto> findById(
            @PathVariable
            @Positive(message="id must be more than 0")
            Long id
    ){
        return ResponseEntity
                .status(200)
                .body(LocationConverter.toDto(locationService.findById(id)));
    }

    @PostMapping
    public ResponseEntity<LocationDto> createLocation(
            @RequestBody
            @Validated(ValidationGroups.OnCreate.class) LocationDto locationDto){
        return ResponseEntity
                .status(200)
                .body(LocationConverter.toDto(
                        locationService.createLocation(
                                LocationConverter.toDomain(locationDto))
                        )
                );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLocation(
            @PathVariable
            @Positive(message="id must be more than 0")
            Long id
    ){
        locationService.deleteLocation(id);
        return ResponseEntity
                .status(204)
                .build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<LocationDto>  updateLocation(
            @PathVariable
            @Positive(message="id must be more than 0")
            Long id,
            @RequestBody
            @Valid
            LocationDto locationDto
    ){
        return ResponseEntity
                .status(200)
                .body(LocationConverter.toDto(
                        locationService.updateLocation(
                                id,
                                LocationConverter.toDomain(locationDto)
                        )
                ));
    }



}
