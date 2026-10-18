package org.example.comment.controllers;


import lombok.AllArgsConstructor;
import org.example.comment.models.Comment;
import org.example.comment.service.CommentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comment")
@AllArgsConstructor

public class CommentController {


    private CommentService commentService;

    @PostMapping("/addComment")
    public Comment addComment(@RequestBody Comment comment) {
        return commentService.createcomment(comment);
    }

    @GetMapping("/getComment")
    public List<Comment> getComment() {
        return commentService.allcomments();
    }

    @GetMapping("/getbyId/{id}")
    public Comment getCommentById(@PathVariable Long id) {
        return commentService.commentById(id);
    }


    @PutMapping("/updateComment/{id}")
    public Comment updateComment(@PathVariable Long id, @RequestBody Comment comment) {
        return commentService.updatecomment(id, comment);
    }

    @DeleteMapping("/deletComment/{id}")
    public void deleteComment(@PathVariable Long id) {
        commentService.deletecomment(id);
    }

    @PostMapping("/savecomment/{clientId}/{commentId}")
    public Comment saveComment(@PathVariable Long clientId, @PathVariable Long commentId) {
        return commentService.addComment(clientId,commentId);
    }

}
