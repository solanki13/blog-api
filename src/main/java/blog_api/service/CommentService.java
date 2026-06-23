package blog_api.service;

import blog_api.exception.ResourceNotFoundException;
import blog_api.model.entity.Comment;
import blog_api.repository.CommentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CommentService {

    private static final Logger logger =
            LoggerFactory.getLogger(CommentService.class);

    private final CommentRepository commentRepository;

    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    // Get all comments
    public List<Comment> getAllComments() {

        logger.info("Fetching all comments");

        return commentRepository.findAll();
    }

    // Create comment
    @Transactional
    public Comment createComment(Comment comment) {

        logger.info("Creating comment by author: {}",
                comment.getAuthor());

        return commentRepository.save(comment);
    }

    // Get comment by ID
    public Comment getCommentById(Long id) {

        logger.info("Fetching comment with id: {}", id);

        return commentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Comment not found with id: " + id));
    }

    // Update comment
    @Transactional
    public Comment updateComment(Long id, Comment commentDetails) {

        logger.info("Updating comment with id: {}", id);

        Comment comment = getCommentById(id);

        comment.setContent(commentDetails.getContent());
        comment.setAuthor(commentDetails.getAuthor());

        return commentRepository.save(comment);
    }

    // Delete comment
    @Transactional
    public void deleteComment(Long id) {

        logger.info("Deleting comment with id: {}", id);

        Comment comment = getCommentById(id);

        commentRepository.delete(comment);
    }
}