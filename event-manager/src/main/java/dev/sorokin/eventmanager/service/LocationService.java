package dev.sorokin.eventmanager.service;

import dev.sorokin.eventmanager.entity.LocationEntity;
import dev.sorokin.eventmanager.model.Location;
import dev.sorokin.eventmanager.repository.LocationRepository;
import dev.sorokin.eventmanager.utils.LocationConverter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

@Service
public class LocationService {

    private final LocationRepository locationRepository;

    public LocationService(LocationRepository locationRepository){
        this.locationRepository = locationRepository;
    }

    public Location findById(Long id){
        validateParams(id);

        return LocationConverter.toDomain(
                locationRepository.findById(id)
                        .orElseThrow(() -> new NoSuchElementException("Location by id=" + id + " doesn't exist"))
        );
    }

    public List<Location> findAll(){
        return locationRepository.findAll().stream().map(LocationConverter::toDomain).toList();
    }

    @Transactional
    public Location createLocation(Location location){
        validateParams(location);
        validateLocationFields(location);

        LocationEntity newLocation = locationRepository.save(LocationConverter.toEntity(location));
        return LocationConverter.toDomain(newLocation);
    }

    @Transactional
    public void deleteLocation(Long id){
        Location location = findById(id);
        locationRepository.delete(LocationConverter.toEntity(location));
    }

    @Transactional
    public Location updateLocation(Long id, Location location){
        Location updatedLocation = findById(id);

        validateParams(location);
        validateUpdateFields(location);

        if (location.getName() != null)
            updatedLocation.setName(location.getName());
        if (location.getAddress() != null)
            updatedLocation.setAddress(location.getAddress());
        if (location.getCapacity() != null)
            updatedLocation.setCapacity(location.getCapacity());

        return LocationConverter.toDomain(
                locationRepository.save(LocationConverter.toEntity(updatedLocation)));
    }

    private void validateParams(Long id){
        Objects.requireNonNull(id, "Location id cannot be null");

        if (id <= 0){
            throw new IllegalArgumentException("Location id must be positive");
        }
    }

    private void validateParams(Location location){
        Objects.requireNonNull(location, "Location cannot be null");
    }

    private void validateLocationFields(Location location) {
        if (location.getName() == null || location.getName().isBlank()) {
            throw new IllegalArgumentException("Location name cannot be blank");
        }

        if (location.getAddress() == null || location.getAddress().isBlank()) {
            throw new IllegalArgumentException("Location address cannot be blank");
        }

        if (location.getCapacity() == null || location.getCapacity() <= 0) {
            throw new IllegalArgumentException("Location capacity must be positive");
        }
    }

    private void validateUpdateFields(Location location) {
        if (location.getName() != null && location.getName().isBlank()) {
            throw new IllegalArgumentException("Location name cannot be blank");
        }

        if (location.getAddress() != null && location.getAddress().isBlank()) {
            throw new IllegalArgumentException("Location address cannot be blank");
        }

        if (location.getCapacity() != null && location.getCapacity() <= 0) {
            throw new IllegalArgumentException("Location capacity must be positive");
        }
    }

}
