// // package com.examly.springapp.controller;

// // import java.util.List;

// // import org.springframework.beans.factory.annotation.Autowired;
// // import org.springframework.http.HttpStatus;
// // import org.springframework.http.ResponseEntity;
// // import org.springframework.web.bind.annotation.*;

// // import com.examly.springapp.model.Department;
// // import com.examly.springapp.service.DepartmentService;

// // @RestController
// // @RequestMapping("/api/departments")
// // public class DepartmentController {

// //     @Autowired
// //     private DepartmentService departmentService;

// //     @PostMapping
// //     public ResponseEntity<Department> addDepartment(@RequestBody Department department) {
// //         Department saved = departmentService.addDepartment(department);
// //         return new ResponseEntity<>(saved, HttpStatus.CREATED);
// //     }
// //     @GetMapping
// //     public ResponseEntity<List<Department>> getAllDepartments() {
// //         return new ResponseEntity<>(departmentService.getAllDepartments(), HttpStatus.OK);
// //     }

   
// //     @GetMapping("/{id}")
// //     public ResponseEntity<Department> getDepartmentById(@PathVariable Long id) {
// //         Department dept = departmentService.getDepartmentById(id);
// //         return new ResponseEntity<>(dept, HttpStatus.OK);
// //     }

   
// //     @PutMapping("/{id}")
// //     public ResponseEntity<Department> updateDepartment(
// //             @PathVariable Long id,
// //             @RequestBody Department department) {

// //         Department updated = departmentService.updateDepartment(id, department);
// //         return new ResponseEntity<>(updated, HttpStatus.OK);
// //     }
// // }
// package com.examly.springapp.controller;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.data.domain.Page;
// import org.springframework.data.domain.PageRequest;
// import org.springframework.data.domain.Pageable;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import com.examly.springapp.model.Department;
// import com.examly.springapp.service.DepartmentService;

// @RestController
// @RequestMapping("/api/departments")
// public class DepartmentController {

//     @Autowired
//     private DepartmentService departmentService;

//     // ---------- DAY 8 ENDPOINTS (UNCHANGED) ----------

//     @PostMapping
//     public ResponseEntity<Department> addDepartment(@RequestBody Department department) {
//         Department saved = departmentService.addDepartment(department);
//         return new ResponseEntity<>(saved, HttpStatus.CREATED);
//     }

//     @GetMapping
//     public ResponseEntity<List<Department>> getAllDepartments() {
//         return new ResponseEntity<>(departmentService.getAllDepartments(), HttpStatus.OK);
//     }

//     @GetMapping("/{id}")
//     public ResponseEntity<Department> getDepartmentById(@PathVariable Long id) {
//         Department dept = departmentService.getDepartmentById(id);
//         return new ResponseEntity<>(dept, HttpStatus.OK);
//     }

//     @PutMapping("/{id}")
//     public ResponseEntity<Department> updateDepartment(
//             @PathVariable Long id,
//             @RequestBody Department department) {

//         Department updated = departmentService.updateDepartment(id, department);
//         return new ResponseEntity<>(updated, HttpStatus.OK);
//     }

//     // ---------- DAY 9 PAGINATION ENDPOINT (ADD THIS) ----------

//     @GetMapping("/page/{page}/{size}")
//     public Page<Department> getDepartmentsWithPagination(
//             @PathVariable int page,
//             @PathVariable int size) {

//         Pageable pageable = PageRequest.of(page, size);
//         return departmentService.getDepartmentsWithPagination(pageable);
//     }
// }
package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Department;
import com.examly.springapp.service.DepartmentService;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    // -------- DAY 8 METHODS (ALREADY PRESENT) --------

    @PostMapping
    public ResponseEntity<Department> addDepartment(@RequestBody Department department) {
        Department saved = departmentService.addDepartment(department);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartments() {
        return new ResponseEntity<>(departmentService.getAllDepartments(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable Long id) {
        Department dept = departmentService.getDepartmentById(id);
        return new ResponseEntity<>(dept, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Department> updateDepartment(
            @PathVariable Long id,
            @RequestBody Department department) {

        Department updated = departmentService.updateDepartment(id, department);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    // -------- ADD THIS METHOD BELOW (DAY 9) --------

    @GetMapping("/page/{page}/{size}")
    public Page<Department> getDepartmentsWithPagination(
            @PathVariable int page,
            @PathVariable int size) {

        Pageable pageable = PageRequest.of(page, size);
        return departmentService.getDepartmentsWithPagination(pageable);
    }
}
