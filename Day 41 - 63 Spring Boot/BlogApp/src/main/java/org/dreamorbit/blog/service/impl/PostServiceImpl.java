package org.dreamorbit.blog.service.impl;

import java.util.Date;
import java.util.List;

import org.dreamorbit.blog.entities.Category;
import org.dreamorbit.blog.entities.Post;
import org.dreamorbit.blog.entities.User;
import org.dreamorbit.blog.exception.ResourceNotFoundException;
import org.dreamorbit.blog.payloads.PostDto;
import org.dreamorbit.blog.repository.CategoryRepository;
import org.dreamorbit.blog.repository.PostRepository;
import org.dreamorbit.blog.repository.UsersRepository;
import org.dreamorbit.blog.service.PostService;
import org.modelmapper.ModelMapper;
import org.modelmapper.internal.bytebuddy.asm.Advice.This;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class PostServiceImpl implements PostService {

	@Autowired
	private PostRepository postRepo;
	@Autowired
	private ModelMapper mapper;
	@Autowired
	private UsersRepository userRepo;
	@Autowired
	private CategoryRepository categoryRepo;
	
	@Override
	public PostDto createPost(PostDto dto) {
		User user = this.userRepo.findById(dto.getUserId()).orElseThrow(()-> new ResourceNotFoundException("Post", "Id", dto.getUserId()));
		Category category = this.categoryRepo.findById(dto.getCategoryId()).orElseThrow(()-> new ResourceNotFoundException("Post", "Id", dto.getCategoryId()));

		Post post = this.mapper.map(dto, Post.class);
		post.setAddedDate(new Date());
		post.setUser(user);
		post.setCategory(category);
		
		Post savedPost = this.postRepo.save(post);
		return this.mapper.map(savedPost, PostDto.class);
	}

	@Override
	public PostDto getPostById(int id) {
		Post post = this.postRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Post", "Id", id));
	
		return this.mapper.map(post, PostDto.class);
	}

	@Override
	public List<PostDto> getAllPosts() {
		List<Post> posts = this.postRepo.findAll();
		List<PostDto> postDtos = posts.stream().map( e -> this.mapper.map(e, PostDto.class)).toList();
		return postDtos;
	}

	@Override
	public PostDto updatePost(PostDto dto, int id) {
		User user = this.userRepo.findById(dto.getUserId())
				.orElseThrow(()-> new ResourceNotFoundException("Post", "Id", dto.getUserId()));
		
		Category category = this.categoryRepo.findById(dto.getCategoryId())
				.orElseThrow(()-> new ResourceNotFoundException("Post", "Id", dto.getCategoryId()));
		
		
		Post post = this.postRepo.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("Post", "Id", id));
		
		post.setUser(user);
		post.setCategory(category);
		post.setAddedDate(new Date());
		
		return this.mapper.map(post, PostDto.class);
	}

	@Override
	public void deletePost(int id) {
		Post post = this.postRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Post", "Id", id));
		postRepo.delete(post);

	}

	@Override
	public List<PostDto> findByUserid(int id) {
		User user = this.userRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("User", "Id", id));
		
		List<Post> posts = this.postRepo.findByUser(user);
		
		List<PostDto> postDtos = posts.stream().map(e->this.mapper.map(e, PostDto.class)).toList();
		return postDtos;
	}

	@Override
	public List<PostDto> findByCategoryid(int id) {
		Category category = this.categoryRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Category", "Id", id));
		
		List<Post> posts = this.postRepo.findByCategory(category);
		
		return posts.stream().map(post-> this.mapper.map(post, PostDto.class)).toList();
	}

}
