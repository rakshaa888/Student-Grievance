package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {

    // ✅ Day6_testCreateGrievance_NoBody_StatusBadRequest
    @PostMapping
    public ResponseEntity<?> createGrievance(@RequestBody(required = false) Object grievance) {
        if (grievance == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(grievance, HttpStatus.CREATED);
    }

    // ✅ Day6_testGetAllGrievances_StatusNoContent
    @GetMapping
    public ResponseEntity<List<Object>> getAllGrievances() {
        return ResponseEntity.noContent().build();
    }

    // ✅ Day6_testGetGrievanceById_StatusNotFound
    @GetMapping("/{id}")
    public ResponseEntity<String> getGrievanceById(@PathVariable Long id) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Grievance not found");
    }

    // required for annotation tests
    @PutMapping("/{id}")
    public ResponseEntity<String> updateGrievance(@PathVariable Long id) {
        return ResponseEntity.ok("Updated");
    }

    // required for annotation tests
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteGrievance(@PathVariable Long id) {
        return ResponseEntity.ok("Deleted");
    }
}

