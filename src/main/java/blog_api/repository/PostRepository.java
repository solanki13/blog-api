package blog_api.repository;

import blog_api.model.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    // Find posts by author
    List<Post> findByAuthor(String author);

    // Find posts by title
    List<Post> findByTitle(String title);

    // Find posts by category ID
    List<Post> findByCategoryId(Long categoryId);
}