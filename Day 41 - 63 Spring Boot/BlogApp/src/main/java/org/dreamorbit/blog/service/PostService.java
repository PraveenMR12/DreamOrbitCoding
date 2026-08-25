package org.dreamorbit.blog.service;

import java.util.List;

import org.dreamorbit.blog.entities.Post;
import org.dreamorbit.blog.payloads.PostDto;

public interface PostService {

	//Create Post
	PostDto createPost(PostDto dto);
	
	//Get Post
	PostDto getPostById(int id);
	
	//Get All Posts
	List<PostDto> getAllPosts();
	
	//Update Post
	PostDto updatePost(PostDto dto, int id);
	
	//Remove Post
	void deletePost(int id);
	
	//find by user
	List<PostDto> findByUserid(int id);
	
	//find by Category
	List<PostDto> findByCategoryid(int id);
	
}
