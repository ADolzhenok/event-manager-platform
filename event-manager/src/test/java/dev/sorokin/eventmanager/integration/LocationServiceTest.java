package dev.sorokin.eventmanager.integration;


import dev.sorokin.eventmanager.model.Location;
import dev.sorokin.eventmanager.repository.LocationRepository;
import dev.sorokin.eventmanager.service.LocationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class LocationServiceTest {

    @Autowired
    private LocationService locationService;

    @Autowired
    private LocationRepository locationRepository;

    private Location createLocation() {
        return Location.builder()
                .name("Conference Hall")
                .address("Minsk, Independence Avenue 1")
                .capacity(100)
                .build();
    }

    // CREATE

    @Test
    void shouldCreateLocation() {
        // Arrange
        Location location = createLocation();

        // Act
        Location createdLocation = locationService.createLocation(location);

        // Assert
        assertNotNull(createdLocation.getId());
        assertEquals(location.getName(), createdLocation.getName());
        assertEquals(location.getAddress(), createdLocation.getAddress());
        assertEquals(location.getCapacity(), createdLocation.getCapacity());

        assertTrue(locationRepository.existsById(createdLocation.getId()));
    }

    @Test
    void shouldThrowNullPointerExceptionWhenCreatingNullLocation() {
        // Act & Assert
        assertThrows(
                NullPointerException.class,
                () -> locationService.createLocation(null)
        );
    }

    @Test
    void shouldThrowIllegalArgumentExceptionWhenCreatingLocationWithBlankName() {
        // Arrange
        Location location = Location.builder()
                .name("   ")
                .address("Minsk, Independence Avenue 1")
                .capacity(100)
                .build();

        // Act & Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> locationService.createLocation(location)
        );
    }

    @Test
    void shouldThrowIllegalArgumentExceptionWhenCreatingLocationWithBlankAddress() {
        // Arrange
        Location location = Location.builder()
                .name("Conference Hall")
                .address(" ")
                .capacity(100)
                .build();

        // Act & Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> locationService.createLocation(location)
        );
    }

    @Test
    void shouldThrowIllegalArgumentExceptionWhenCreatingLocationWithNullCapacity() {
        // Arrange
        Location location = Location.builder()
                .name("Conference Hall")
                .address("Minsk, Independence Avenue 1")
                .capacity(null)
                .build();

        // Act & Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> locationService.createLocation(location)
        );
    }

    @Test
    void shouldThrowIllegalArgumentExceptionWhenCreatingLocationWithInvalidCapacity() {
        // Arrange
        Location location = Location.builder()
                .name("Conference Hall")
                .address("Minsk, Independence Avenue 1")
                .capacity(-10)
                .build();

        // Act & Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> locationService.createLocation(location)
        );
    }

    // FIND BY ID

    @Test
    void shouldFindLocationById() {
        // Arrange
        Location createdLocation =
                locationService.createLocation(createLocation());

        // Act
        Location foundLocation =
                locationService.findById(createdLocation.getId());

        // Assert
        assertEquals(createdLocation, foundLocation);
    }

    @Test
    void shouldThrowNoSuchElementExceptionWhenFindingNonExistentLocation() {
        // Arrange
        Long nonExistentId = Long.MAX_VALUE;

        // Act & Assert
        assertThrows(
                NoSuchElementException.class,
                () -> locationService.findById(nonExistentId)
        );
    }

    @Test
    void shouldThrowNullPointerExceptionWhenFindingLocationWithNullId() {
        // Act & Assert
        assertThrows(
                NullPointerException.class,
                () -> locationService.findById(null)
        );
    }

    @Test
    void shouldThrowIllegalArgumentExceptionWhenFindingLocationWithInvalidId() {
        // Arrange
        Long invalidId = -1L;

        // Act & Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> locationService.findById(invalidId)
        );
    }

    // FIND ALL

    @Test
    void shouldFindAllLocations() {
        // Arrange
        Location firstLocation =
                locationService.createLocation(createLocation());

        Location secondLocation = locationService.createLocation(
                Location.builder()
                        .name("Meeting Room")
                        .address("Minsk, Lenina 10")
                        .capacity(50)
                        .build()
        );

        // Act
        List<Location> locations = locationService.findAll();

        // Assert
        assertTrue(locations.contains(firstLocation));
        assertTrue(locations.contains(secondLocation));
    }

    // UPDATE

    @Test
    void shouldUpdateLocation() {
        // Arrange
        Location createdLocation =
                locationService.createLocation(createLocation());

        Location update = Location.builder()
                .name("Updated Conference Hall")
                .address("Minsk, Pobediteley Avenue 20")
                .capacity(200)
                .build();

        // Act
        Location updatedLocation = locationService.updateLocation(
                createdLocation.getId(),
                update
        );

        // Assert
        Location foundLocation =
                locationService.findById(createdLocation.getId());

        assertEquals(updatedLocation, foundLocation);
    }

    @Test
    void shouldPartiallyUpdateLocation() {
        // Arrange
        Location createdLocation =
                locationService.createLocation(createLocation());

        Location update = Location.builder()
                .name("Updated Hall")
                .build();

        // Act
        Location updatedLocation = locationService.updateLocation(
                createdLocation.getId(),
                update
        );

        // Assert
        assertEquals(createdLocation.getAddress(), updatedLocation.getAddress());
        assertEquals(createdLocation.getCapacity(), updatedLocation.getCapacity());
    }

    @Test
    void shouldThrowNoSuchElementExceptionWhenUpdatingNonExistentLocation() {
        // Arrange
        Location update = Location.builder()
                .name("Updated Hall")
                .build();

        // Act & Assert
        assertThrows(
                NoSuchElementException.class,
                () -> locationService.updateLocation(Long.MAX_VALUE, update)
        );
    }

    @Test
    void shouldThrowNullPointerExceptionWhenUpdatingWithNullLocation() {
        // Arrange
        Location createdLocation =
                locationService.createLocation(createLocation());

        // Act & Assert
        assertThrows(
                NullPointerException.class,
                () -> locationService.updateLocation(
                        createdLocation.getId(),
                        null
                )
        );
    }

    @Test
    void shouldThrowNullPointerExceptionWhenUpdatingWithNullId() {
        // Arrange
        Location update = Location.builder()
                .name("Updated Hall")
                .build();

        // Act & Assert
        assertThrows(
                NullPointerException.class,
                () -> locationService.updateLocation(null, update)
        );
    }

    @Test
    void shouldThrowIllegalArgumentExceptionWhenUpdatingWithInvalidId() {
        // Arrange
        Location update = Location.builder()
                .name("Updated Hall")
                .build();

        // Act & Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> locationService.updateLocation(-1L, update)
        );
    }

    @Test
    void shouldThrowIllegalArgumentExceptionWhenUpdatingWithBlankName() {
        // Arrange
        Location createdLocation =
                locationService.createLocation(createLocation());

        Location update = Location.builder()
                .name(" ")
                .build();

        // Act & Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> locationService.updateLocation(
                        createdLocation.getId(),
                        update
                )
        );
    }

    @Test
    void shouldThrowIllegalArgumentExceptionWhenUpdatingWithBlankAddress() {
        // Arrange
        Location createdLocation =
                locationService.createLocation(createLocation());

        Location update = Location.builder()
                .address(" ")
                .build();

        // Act & Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> locationService.updateLocation(
                        createdLocation.getId(),
                        update
                )
        );
    }

    @Test
    void shouldThrowIllegalArgumentExceptionWhenUpdatingWithInvalidCapacity() {
        // Arrange
        Location createdLocation =
                locationService.createLocation(createLocation());

        Location update = Location.builder()
                .capacity(-10)
                .build();

        // Act & Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> locationService.updateLocation(
                        createdLocation.getId(),
                        update
                )
        );
    }

    // DELETE

    @Test
    void shouldDeleteLocation() {
        // Arrange
        Location createdLocation =
                locationService.createLocation(createLocation());

        Long locationId = createdLocation.getId();

        // Act
        locationService.deleteLocation(locationId);

        // Assert
        assertFalse(locationRepository.existsById(locationId));
    }

    @Test
    void shouldThrowNoSuchElementExceptionWhenDeletingNonExistentLocation() {
        // Arrange
        Long nonExistentId = Long.MAX_VALUE;

        // Act & Assert
        assertThrows(
                NoSuchElementException.class,
                () -> locationService.deleteLocation(nonExistentId)
        );
    }

    @Test
    void shouldThrowNullPointerExceptionWhenDeletingLocationWithNullId() {
        // Act & Assert
        assertThrows(
                NullPointerException.class,
                () -> locationService.deleteLocation(null)
        );
    }

    @Test
    void shouldThrowIllegalArgumentExceptionWhenDeletingLocationWithInvalidId() {
        // Arrange
        Long invalidId = -1L;

        // Act & Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> locationService.deleteLocation(invalidId)
        );
    }

}
