package org.example.comment.service.Imple;


import org.example.comment.clientfeign.ClientFeign;
import org.example.comment.clientfeign.ProductFeign;
import org.example.comment.dtos.ClientResponse;
import org.example.comment.dtos.ProductResponse;
import org.example.comment.models.Comment;
import org.example.comment.repository.CommentRepository;
import org.example.comment.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {



    @Autowired
    private CommentRepository commentRepository;
    @Autowired
    private ClientFeign clientFeign;
    @Autowired
    private ProductFeign productFeign;


    @Override
    public Comment createcomment(Comment comment) {

        return commentRepository.save(comment);
    }

    @Override
    public List<Comment> allcomments() {
        return commentRepository.findAll();
    }

    @Override
    public Comment commentById(Long id) {
        return commentRepository.findById(id).get();
    }

    @Override
    public Comment updatecomment(Long id, Comment comment) {
        Comment existingComment = commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found"));

        // Mettre à jour les champs
        existingComment.setClientId(comment.getClientId());
        existingComment.setProductId(comment.getProductId());
        existingComment.setDateAdded(comment.getDateAdded()); // date au format yyyy/MM/dd

        // Sauvegarder et retourner le commentaire mis à jour
        return commentRepository.save(existingComment);
    }


    @Override
    public void deletecomment(Long id) {
        commentRepository.deleteById(id);
    }

    @Override
    public Comment addComment(Long clientId, Long productId) {
        // Vérifier si le client existe (appel Feign)
        ClientResponse client = clientFeign.getClientById(clientId);
        if (client == null) {
            throw new RuntimeException("Client not found with id: " + clientId);
        }

        // Vérifier si le produit existe (appel Feign)
        ProductResponse product = productFeign.getProductById(productId);
        if (product == null) {
            throw new RuntimeException("Product not found with id: " + productId);
        }

        // Créer l'objet Favorie
        Comment comment = new Comment();
        comment.setClientId(clientId);
        comment.setProductId(productId);
        comment.setDateAdded(LocalDate.now()); // si tu as une date

        // Sauvegarder dans la DB
        return commentRepository.save(comment);
    }
}
