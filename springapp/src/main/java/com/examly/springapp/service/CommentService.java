package com.examly.springapp.service;

import com.examly.springapp.model.Comment;
import java.util.List;
import java.util.Optional;

public interface CommentService {
    Comment createComment(Comment comment);
    List<Comment> getAllComments();
    Optional<Comment> getCommentById(Long id);
    List<Comment> getCommentsByTask(Long taskId);
    List<Comment> getCommentsByUser(Long userId);
}
