package blog_api.service;

import blog_api.exception.ResourceNotFoundException;
import blog_api.model.entity.Post;
import blog_api.repository.PostRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PostService {

    private static final Logger logger =
            LoggerFactory.getLogger(PostService.class);

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    // Get all posts with pagination and sorting
    public Page<Post> getAllPosts(int page, int size, String sortBy) {

        Pageable pageable =
                PageRequest.of(page, size, Sort.by(sortBy));

        return postRepository.findAll(pageable);
    }

    // Create post
    @Transactional
    public Post createPost(Post post) {

        logger.info("Creating post with title: {}", post.getTitle());

        return postRepository.save(post);
    }

    // Get post by ID
    public Post getPostById(Long id) {

        logger.info("Fetching post with id: {}", id);

        return postRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Post not found with id: " + id));
    }

    // Update post
    @Transactional
    public Post updatePost(Long id, Post postDetails) {

        logger.info("Updating post with id: {}", id);

        Post post = getPostById(id);

        post.setTitle(postDetails.getTitle());
        post.setContent(postDetails.getContent());
        post.setAuthor(postDetails.getAuthor());

        return postRepository.save(post);
    }

    // Delete post
    @Transactional
    public void deletePost(Long id) {

        logger.info("Deleting post with id: {}", id);

        Post post = getPostById(id);

        postRepository.delete(post);
    }

    // Find posts by author
    public List<Post> getPostsByAuthor(String author) {

        logger.info("Fetching posts by author: {}", author);

        return postRepository.findByAuthor(author);
    }

    // Find posts by category
    public List<Post> getPostsByCategory(Long categoryId) {

        logger.info("Fetching posts for category id: {}", categoryId);

        return postRepository.findByCategoryId(categoryId);
    }
}