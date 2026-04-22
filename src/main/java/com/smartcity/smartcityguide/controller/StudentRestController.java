package com.smartcity.smartcityguide.controller;

import com.smartcity.smartcityguide.model.Institute;
import com.smartcity.smartcityguide.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/institutes")
public class StudentRestController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public List<Institute> getAllInstitutes() {
        return studentService.getAllInstitutes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Institute> getInstituteById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getInstituteById(id));
    }

    @GetMapping("/type/{type}")
    public List<Institute> getByType(@PathVariable String type) {
        return studentService.getInstitutesByType(type);
    }

    @GetMapping("/search")
    public List<Institute> searchInstitutes(@RequestParam String name) {
        return studentService.searchInstitutes(name);
    }

    @PostMapping
    public Institute addInstitute(@RequestBody Institute institute) {
        return studentService.addInstitute(institute);
    }

    @PutMapping("/{id}")
    public Institute updateInstitute(@PathVariable Long id, @RequestBody Institute institute) {
        return studentService.updateInstitute(id, institute);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstitute(@PathVariable Long id) {
        studentService.deleteInstitute(id);
        return ResponseEntity.noContent().build();
    }
}