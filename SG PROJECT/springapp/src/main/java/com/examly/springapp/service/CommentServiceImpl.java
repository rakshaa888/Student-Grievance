// package com.examly.springapp.service;

// public class CommentServiceImpl {

// }
// package com.examly.springapp.service;

// import java.util.ArrayList;
// import java.util.List;
// import org.springframework.stereotype.Service;
// import com.examly.springapp.model.Comment;

// @Service
// public class CommentServiceImpl implements CommentService {

//     private final List<Comment> comments = new ArrayList<>();
//     private Long idCounter = 1L;

//     @Override
//     public Comment addComment(Comment comment) {
//         comment.setCommentId(idCounter++);
//         comments.add(comment);
//         return comment;
//     }

//     @Override
//     public List<Comment> getAllComments() {
//         return comments;
//     }

//     @Override
//     public Comment getCommentById(Long id) {
//         return comments.stream()
//                 .filter(c -> c.getCommentId().equals(id))
//                 .findFirst()
//                 .orElse(null);
//     }

//     @Override
//     public Comment updateComment(Long id, Comment comment) {
//         Comment existing = getCommentById(id);
//         if (existing != null) {
//             existing.setContent(comment.getContent());
//             existing.setInternal(comment.isInternal());
//         }
//         return existing;
//     }
// }
package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Comment;

@Service
public class CommentServiceImpl implements CommentService {

    private final List<Comment> comments = new ArrayList<>();
    private Long idCounter = 1L;

    @Override
    public Comment addComment(Comment comment) {
        comment.setCommentId(idCounter++);
        comments.add(comment);
        return comment;
    }

    @Override
    public List<Comment> getAllComments() {
        return comments;
    }

    @Override
    public Comment getCommentById(Long id) {
        return comments.stream()
                .filter(c -> c.getCommentId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Comment updateComment(Long id, Comment comment) {
        Comment existing = getCommentById(id);
        if (existing != null) {
            existing.setContent(comment.getContent());
            // ✅ UPDATED LINE
            existing.setIsInternal(comment.getIsInternal());
        }
        return existing;
    }
}
