
// package com.examly.springapp.service;

// import java.util.ArrayList;
// import java.util.List;

// import org.springframework.stereotype.Service;

// import com.examly.springapp.model.GrievanceCategory;

// @Service
// public class GrievanceCategoryServiceImpl implements GrievanceCategoryService {

//     private final List<GrievanceCategory> categories = new ArrayList<>();
//     private Long idCounter = 1L;

//     @Override
//     public GrievanceCategory addCategory(GrievanceCategory category) {
//         category.setCategoryId(idCounter++);
//         categories.add(category);
//         return category;
//     }

//     @Override
//     public List<GrievanceCategory> getAllCategories() {
//         return categories;
//     }

//     @Override
//     public GrievanceCategory getCategoryById(Long id) {
//         return categories.stream()
//                 .filter(c -> c.getCategoryId().equals(id))
//                 .findFirst()
//                 .orElse(null);
//     }

//     @Override
//     public GrievanceCategory updateCategory(Long id, GrievanceCategory category) {
//         GrievanceCategory existing = getCategoryById(id);
//         if (existing != null) {
//             existing.setCategoryName(category.getCategoryName());
//             existing.setDescription(category.getDescription());
//         }
//         return existing;
//     }

//     @Override
//     public List<GrievanceCategory> searchCategories(String keyword) {
//         // TODO Auto-generated method stub
//         throw new UnsupportedOperationException("Unimplemented method 'searchCategories'");
//     }
// }
package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.GrievanceCategory;

@Service
public class GrievanceCategoryServiceImpl implements GrievanceCategoryService {

    private final List<GrievanceCategory> categories = new ArrayList<>();
    private Long idCounter = 1L;

    @Override
    public GrievanceCategory addCategory(GrievanceCategory category) {
        category.setCategoryId(idCounter++);
        categories.add(category);
        return category;
    }

    @Override
    public List<GrievanceCategory> getAllCategories() {
        return categories;
    }

    @Override
    public GrievanceCategory getCategoryById(Long id) {
        return categories.stream()
                .filter(c -> c.getCategoryId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public GrievanceCategory updateCategory(Long id, GrievanceCategory category) {
        GrievanceCategory existing = getCategoryById(id);
        if (existing != null) {
            existing.setCategoryName(category.getCategoryName());
            existing.setDescription(category.getDescription());
        }
        return existing;
    }

    @Override
    public List<GrievanceCategory> searchCategories(String keyword) {
        return categories.stream()
                .filter(c -> c.getCategoryName().toLowerCase().contains(keyword.toLowerCase())
                        || c.getDescription().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }
}
