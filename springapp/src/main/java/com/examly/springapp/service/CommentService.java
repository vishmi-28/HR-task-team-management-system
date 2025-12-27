package com.examly.springapp.service;

import com.examly.springapp.model.Comment;
import java.util.List;

public interface CommentService {
    Comment addComment(Comment comment);
    List<Comment> getAllComments();
    Comment getCommentById(Long id);
    List<Comment> getCommentsByTaskId(Long taskId);
    List<Comment> getCommentsByUserId(Long userId);
    void deleteComment(Long id);
}
