package com.smartcity.smartcityguide.service;

import com.smartcity.smartcityguide.exception.ResourceNotFoundException;
import com.smartcity.smartcityguide.model.Institute;
import com.smartcity.smartcityguide.repository.InstituteRepository;
import com.smartcity.smartcityguide.util.SlugUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private InstituteRepository instituteRepository;

    // ─── Non-paginated (for map, API, etc.) ──────────────────
    public List<Institute> getAllInstitutes() {
        return instituteRepository.findAll();
    }

    public Institute getInstituteById(Long id) {
        return instituteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Institute not found with id: " + id));
    }

    public Institute getInstituteBySlug(String slug) {
        return instituteRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Institute not found: " + slug));
    }

    public List<Institute> getInstitutesByType(String type) {
        return instituteRepository.findByType(type.toUpperCase());
    }

    public List<Institute> searchInstitutes(String keyword) {
        return instituteRepository.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword);
    }

    public List<String> getAllTypes() {
        return instituteRepository.findDistinctTypes();
    }

    // ─── Paginated queries ───────────────────────────────────
    public Page<Institute> getAllInstitutesPaged(Pageable pageable) {
        return instituteRepository.findAll(pageable);
    }

    public Page<Institute> getInstitutesByTypePaged(String type, Pageable pageable) {
        return instituteRepository.findByType(type, pageable);
    }

    public Page<Institute> searchInstitutesPaged(String keyword, Pageable pageable) {
        return instituteRepository.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword, pageable);
    }

    // ─── CRUD ────────────────────────────────────────────────
    public Institute addInstitute(Institute institute) {
        generateSlugIfNeeded(institute);
        return instituteRepository.save(institute);
    }

    public Institute updateInstitute(Long id, Institute updatedInstitute) {
        Institute existing = getInstituteById(id);
        existing.setName(updatedInstitute.getName());
        existing.setType(updatedInstitute.getType());
        existing.setAddress(updatedInstitute.getAddress());
        existing.setLatitude(updatedInstitute.getLatitude());
        existing.setLongitude(updatedInstitute.getLongitude());
        existing.setWebsite(updatedInstitute.getWebsite());
        existing.setRating(updatedInstitute.getRating());
        existing.setDescription(updatedInstitute.getDescription());
        existing.setImageUrl(updatedInstitute.getImageUrl());
        // Regenerate slug if name changed
        existing.setSlug(SlugUtils.generateSlug(updatedInstitute.getName()));
        return instituteRepository.save(existing);
    }

    public void deleteInstitute(Long id) {
        Institute existing = getInstituteById(id);
        instituteRepository.delete(existing);
    }

    public Institute saveInstitute(Institute institute) {
        generateSlugIfNeeded(institute);
        return instituteRepository.save(institute);
    }

    private void generateSlugIfNeeded(Institute institute) {
        if (institute.getSlug() == null || institute.getSlug().isBlank()) {
            String baseSlug = SlugUtils.generateSlug(institute.getName());
            String slug = baseSlug;
            int counter = 1;
            while (instituteRepository.findBySlug(slug).isPresent()) {
                slug = baseSlug + "-" + counter++;
            }
            institute.setSlug(slug);
        }
    }
}