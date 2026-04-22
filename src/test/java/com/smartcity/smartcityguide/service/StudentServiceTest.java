package com.smartcity.smartcityguide.service;

import com.smartcity.smartcityguide.exception.ResourceNotFoundException;
import com.smartcity.smartcityguide.model.Institute;
import com.smartcity.smartcityguide.repository.InstituteRepository;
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
class StudentServiceTest {

    @Mock
    private InstituteRepository instituteRepository;

    @InjectMocks
    private StudentService studentService;

    private Institute institute;

    @BeforeEach
    void setUp() {
        institute = new Institute();
        institute.setId(1L);
        institute.setName("IIT Roorkee");
        institute.setType("UNIVERSITY");
        institute.setAddress("Roorkee");
        institute.setDescription("Premier technical university.");
    }

    @Test
    @DisplayName("getAllInstitutes returns list of all institutes")
    void testGetAllInstitutes() {
        when(instituteRepository.findAll()).thenReturn(List.of(institute));

        List<Institute> result = studentService.getAllInstitutes();

        assertEquals(1, result.size());
        assertEquals("IIT Roorkee", result.get(0).getName());
        verify(instituteRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("getInstituteById returns correct institute when id exists")
    void testGetInstituteById_Found() {
        when(instituteRepository.findById(1L)).thenReturn(Optional.of(institute));

        Institute result = studentService.getInstituteById(1L);

        assertNotNull(result);
        assertEquals("IIT Roorkee", result.getName());
        assertEquals("UNIVERSITY", result.getType());
    }

    @Test
    @DisplayName("getInstituteById throws ResourceNotFoundException when not found")
    void testGetInstituteById_NotFound() {
        when(instituteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            studentService.getInstituteById(99L);
        });
    }

    @Test
    @DisplayName("saveInstitute persists and returns the saved institute")
    void testSaveInstitute() {
        when(instituteRepository.findBySlug("iit-roorkee")).thenReturn(Optional.empty());
        when(instituteRepository.save(institute)).thenReturn(institute);

        Institute result = studentService.saveInstitute(institute);

        assertNotNull(result);
        assertEquals("IIT Roorkee", result.getName());
        assertEquals("iit-roorkee", result.getSlug());
        verify(instituteRepository, times(1)).save(institute);
    }

    @Test
    @DisplayName("deleteInstitute fetches entity and calls delete")
    void testDeleteInstitute() {
        when(instituteRepository.findById(1L)).thenReturn(Optional.of(institute));

        studentService.deleteInstitute(1L);

        verify(instituteRepository, times(1)).delete(institute);
    }

    @Test
    @DisplayName("searchInstitutes returns matching results")
    void testSearchInstitutes() {
        when(instituteRepository
                .findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
                        "IIT", "IIT"))
                .thenReturn(List.of(institute));

        List<Institute> result = studentService.searchInstitutes("IIT");

        assertEquals(1, result.size());
        assertEquals("IIT Roorkee", result.get(0).getName());
    }

    @Test
    @DisplayName("filterByType returns only institutes of given type")
    void testFilterByType() {
        when(instituteRepository.findByType("UNIVERSITY"))
                .thenReturn(List.of(institute));

        List<Institute> result = studentService.getInstitutesByType("UNIVERSITY");

        assertEquals(1, result.size());
        assertEquals("UNIVERSITY", result.get(0).getType());
    }
}