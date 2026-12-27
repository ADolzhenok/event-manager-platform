package dev.sorokin.eventmanager.utils;

import dev.sorokin.eventmanager.dto.LocationDto;
import dev.sorokin.eventmanager.entity.LocationEntity;
import dev.sorokin.eventmanager.model.Location;

import java.util.Objects;

public class LocationConverter {

    public static LocationEntity toEntity(Location location){
        Objects.requireNonNull(location, "Location cannot be null");

        return LocationEntity.builder()
                .id(location.getId())
                .name(location.getName())
                .address(location.getAddress())
                .capacity(location.getCapacity())
                .build();
    }

    public static Location toDomain(LocationEntity locationEntity){
        Objects.requireNonNull(locationEntity, "LocationEntity cannot be null");

        return Location.builder()
                .id(locationEntity.getId())
                .name(locationEntity.getName())
                .address(locationEntity.getAddress())
                .capacity(locationEntity.getCapacity())
                .build();
    }

    public static LocationDto toDto(Location location){
        Objects.requireNonNull(location, "Location cannot be null");

        return new LocationDto(
                location.getId(),
                location.getName(),
                location.getAddress(),
                location.getCapacity()
        );
    }

    public static Location toDomain(LocationDto locationDto){
        Objects.requireNonNull(locationDto, "LocationDto cannot be null");

        return Location.builder()
                .id(locationDto.id())
                .name(locationDto.name())
                .address(locationDto.address())
                .capacity(locationDto.capacity())
                .build();
    }

}
