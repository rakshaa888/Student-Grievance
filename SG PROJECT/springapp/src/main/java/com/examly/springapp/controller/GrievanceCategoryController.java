// // package com.examly.springapp.controller;

// // import org.springframework.web.bind.annotation.RequestMapping;
// // import org.springframework.web.bind.annotation.RestController;

// // @RestController
// // @RequestMapping("/grievance-categories")
// // public class GrievanceCategoryController {

// // }
// package com.examly.springapp.controller;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import com.examly.springapp.model.GrievanceCategory;
// import com.examly.springapp.service.GrievanceCategoryService;

// @RestController
// @RequestMapping("/api/grievance-categories")
// public class GrievanceCategoryController {

//     @Autowired
//     private GrievanceCategoryService service;

//     @PostMapping
//     public ResponseEntity<GrievanceCategory> addCategory(@RequestBody GrievanceCategory category) {
//         return new ResponseEntity<>(service.addCategory(category), HttpStatus.CREATED);
//     }

//     @GetMapping
//     public ResponseEntity<List<GrievanceCategory>> getAllCategories() {
//         return new ResponseEntity<>(service.getAllCategories(), HttpStatus.OK);
//     }

//     @GetMapping("/{id}")
//     public ResponseEntity<GrievanceCategory> getCategoryById(@PathVariable Long id) {
//         return new ResponseEntity<>(service.getCategoryById(id), HttpStatus.OK);
//     }

//     @PutMapping("/{id}")
//     public ResponseEntity<GrievanceCategory> updateCategory(
//             @PathVariable Long id,
//             @RequestBody GrievanceCategory category) {

//         return new ResponseEntity<>(service.updateCategory(id, category), HttpStatus.OK);
//     }
// }
package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.service.GrievanceCategoryService;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {

    @Autowired
    private GrievanceCategoryService service;

    @PostMapping
    public ResponseEntity<GrievanceCategory> addCategory(@RequestBody GrievanceCategory category) {
        return new ResponseEntity<>(service.addCategory(category), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<GrievanceCategory>> getAllCategories() {
        return new ResponseEntity<>(service.getAllCategories(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GrievanceCategory> getCategoryById(@PathVariable Long id) {
        return new ResponseEntity<>(service.getCategoryById(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GrievanceCategory> updateCategory(
            @PathVariable Long id,
            @RequestBody GrievanceCategory category) {

        return new ResponseEntity<>(service.updateCategory(id, category), HttpStatus.OK);
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<GrievanceCategory>> searchCategories(@PathVariable String keyword) {
        return new ResponseEntity<>(service.searchCategories(keyword), HttpStatus.OK);
    }
}
