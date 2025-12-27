//  package com.examly.springapp.service;

// import java.util.ArrayList;
// import java.util.List;

// import org.springframework.stereotype.Service;

// import com.examly.springapp.model.Department;

// @Service
// public class DepartmentServiceImpl implements DepartmentService {

//     private final List<Department> departmentList = new ArrayList<>();
//     private Long idCounter = 1L;

//     @Override
//     public Department addDepartment(Department department) {
//         department.setDepartmentId(idCounter++);
//         departmentList.add(department);
//         return department;
//     }

//     @Override
//     public List<Department> getAllDepartments() {
//         return departmentList;
//     }

//     @Override
//     public Department getDepartmentById(Long id) {
//         return departmentList.stream()
//                 .filter(d -> d.getDepartmentId().equals(id))
//                 .findFirst()
//                 .orElse(null);
//     }

//     @Override
//     public Department updateDepartment(Long id, Department department) {
//         Department existing = getDepartmentById(id);
//         if (existing != null) {
//             existing.setDepartmentName(department.getDepartmentName());
//             existing.setContactEmail(department.getContactEmail());
//             existing.setContactPhone(department.getContactPhone());
//         }
//         return existing;
//     }
// }
package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final List<Department> departmentList = new ArrayList<>();
    private Long idCounter = 1L;

    // ---------- DAY 8 METHODS (UNCHANGED) ----------

    @Override
    public Department addDepartment(Department department) {
        department.setDepartmentId(idCounter++);
        departmentList.add(department);
        return department;
    }

    @Override
    public List<Department> getAllDepartments() {
        return departmentList;
    }

    @Override
    public Department getDepartmentById(Long id) {
        return departmentList.stream()
                .filter(d -> d.getDepartmentId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Department updateDepartment(Long id, Department department) {
        Department existing = getDepartmentById(id);
        if (existing != null) {
            existing.setDepartmentName(department.getDepartmentName());
            existing.setContactEmail(department.getContactEmail());
            existing.setContactPhone(department.getContactPhone());
        }
        return existing;
    }

    // ---------- DAY 9 PAGINATION (IMPORTANT) ----------

    @Override
    public Page<Department> getDepartmentsWithPagination(Pageable pageable) {

        int start = (int) pageable.getOffset();
        int end = Math.min(start + pageable.getPageSize(), departmentList.size());

        List<Department> pageContent;

        if (start >= departmentList.size()) {
            pageContent = new ArrayList<>();
        } else {
            pageContent = departmentList.subList(start, end);
        }

        return new PageImpl<>(pageContent, pageable, departmentList.size());
    }
}
