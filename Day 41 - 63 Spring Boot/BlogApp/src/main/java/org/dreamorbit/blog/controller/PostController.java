package org.dreamorbit.blog.controller;

import java.util.List;

import org.dreamorbit.blog.payloads.ApiResponse;
import org.dreamorbit.blog.payloads.PostDto;
import org.dreamorbit.blog.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/post")
public class PostController {

	@Autowired
	private PostService service;
	
	@PostMapping("/createPost")
	public PostDto createPost(@RequestBody PostDto dto) {
		
		return this.service.createPost(dto);
	}
	
	@GetMapping("/{id}")
	public PostDto getPostById(@PathVariable("id") int id) {
		return this.service.getPostById(id);
	}
	
	@GetMapping("/")
	public List<PostDto> getAllPost() {
		return this.service.getAllPosts();
	}
	
	@PutMapping("/{id}")
	public PostDto updatePost(@PathVariable("id") int id, @RequestBody PostDto dto) {
		return this.service.updatePost(dto, id);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse> deletePost(@PathVariable("id") int id) {
		this.service.deletePost(id);
		return new ResponseEntity<ApiResponse>(new ApiResponse("Post deleted successfully", true), HttpStatus.ACCEPTED);
	}
	
	@GetMapping("/postByUser/{id}")
	public List<PostDto> getPostByUser(@PathVariable("id") int id) {
		return this.service.findByUserid(id);
	}
	
	@GetMapping("/postByCategory/{id}")
	public List<PostDto> getPostByCategory(@PathVariable("id") int id) {
		return this.service.findByCategoryid(id);
	}
	
}
