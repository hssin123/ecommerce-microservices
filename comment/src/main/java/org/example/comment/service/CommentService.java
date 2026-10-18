package org.example.comment.service;

import org.example.comment.models.Comment;

import java.util.List;

public interface CommentService {
    Comment createcomment(Comment comment);
    List<Comment> allcomments();
    Comment commentById(Long id);
    Comment updatecomment(Long id, Comment comment);
    void deletecomment(Long id);
    Comment addComment(Long clientId, Long productId);
}
