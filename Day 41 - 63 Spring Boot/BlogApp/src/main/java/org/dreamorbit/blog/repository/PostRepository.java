package org.dreamorbit.blog.repository;

import java.util.List;

import org.dreamorbit.blog.entities.Category;
import org.dreamorbit.blog.entities.Post;
import org.dreamorbit.blog.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Integer> {

	List<Post> findByUser(User user);

	List<Post> findByCategory(Category category);

}
