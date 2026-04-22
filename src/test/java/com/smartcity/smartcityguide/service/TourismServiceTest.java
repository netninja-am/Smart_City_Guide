package com.smartcity.smartcityguide.service;

import com.smartcity.smartcityguide.exception.ResourceNotFoundException;
import com.smartcity.smartcityguide.model.TouristPlace;
import com.smartcity.smartcityguide.repository.TouristPlaceRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TourismServiceTest {

    @Mock
    private TouristPlaceRepository touristPlaceRepository;

    @InjectMocks
    private TourismService tourismService;

    private TouristPlace place;

    @BeforeEach
    void setUp() {
        place = new TouristPlace();
        place.setId(1L);
        place.setName("Robber's Cave");
        place.setCategory("Nature");
        place.setAddress("Dehradun");
        place.setDescription("A natural cave formation.");
    }

    @Test
    @DisplayName("getAllPlaces returns list of all tourist places")
    void testGetAllPlaces() {
        when(touristPlaceRepository.findAll()).thenReturn(List.of(place));

        List<TouristPlace> result = tourismService.getAllPlaces();

        assertEquals(1, result.size());
        assertEquals("Robber's Cave", result.get(0).getName());
        verify(touristPlaceRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("getPlaceById returns correct place when id exists")
    void testGetPlaceById_Found() {
        when(touristPlaceRepository.findById(1L)).thenReturn(Optional.of(place));

        TouristPlace result = tourismService.getPlaceById(1L);

        assertNotNull(result);
        assertEquals("Robber's Cave", result.getName());
        assertEquals("Nature", result.getCategory());
    }

    @Test
    @DisplayName("getPlaceById throws ResourceNotFoundException when id not found")
    void testGetPlaceById_NotFound() {
        when(touristPlaceRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            tourismService.getPlaceById(99L);
        });
    }

    @Test
    @DisplayName("savePlace persists and returns the saved place")
    void testSavePlace() {
        when(touristPlaceRepository.findBySlug("robbers-cave")).thenReturn(Optional.empty());
        when(touristPlaceRepository.save(place)).thenReturn(place);

        TouristPlace result = tourismService.savePlaces(place);

        assertNotNull(result);
        assertEquals("Robber's Cave", result.getName());
        assertEquals("robbers-cave", result.getSlug());
        verify(touristPlaceRepository, times(1)).save(place);
    }

    @Test
    @DisplayName("deletePlace fetches entity and calls delete")
    void testDeletePlace() {
        when(touristPlaceRepository.findById(1L)).thenReturn(Optional.of(place));

        tourismService.deletePlace(1L);

        verify(touristPlaceRepository, times(1)).delete(place);
    }

    @Test
    @DisplayName("searchPlaces returns matching results")
    void testSearchPlaces() {
        when(touristPlaceRepository
                .findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
                        "cave", "cave"))
                .thenReturn(List.of(place));

        List<TouristPlace> result = tourismService.searchPlaces("cave");

        assertEquals(1, result.size());
        assertEquals("Robber's Cave", result.get(0).getName());
    }

    @Test
    @DisplayName("getPlacesByCategory returns only places of given category")
    void testFilterByCategory() {
        when(touristPlaceRepository.findByCategory("NATURE"))
                .thenReturn(List.of(place));

        List<TouristPlace> result = tourismService.getPlacesByCategory("Nature");

        assertEquals(1, result.size());
        assertEquals("Nature", result.get(0).getCategory());
    }
}