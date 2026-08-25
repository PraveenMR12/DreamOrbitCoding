package org.dreamorbit.blog.service.impl;

import java.util.List;

import org.dreamorbit.blog.entities.Category;
import org.dreamorbit.blog.exception.ResourceNotFoundException;
import org.dreamorbit.blog.payloads.CategoryDto;
import org.dreamorbit.blog.repository.CategoryRepository;
import org.dreamorbit.blog.service.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements CategoryService {
	
	@Autowired
	private CategoryRepository repo;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public CategoryDto createCategory(CategoryDto categoryDto) {
		Category savedCategory = repo.save(this.modelMapper.map(categoryDto, Category.class));
		return this.modelMapper.map(savedCategory, CategoryDto.class);
	}

	@Override
	public CategoryDto getCategory(int id) {
		Category category = this.repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Category", "id", id));
		return this.modelMapper.map(category, CategoryDto.class);
	}

	@Override
	public List<CategoryDto> getAllCategorys() {
		
		return this.repo.findAll().stream()
				.map(category->this.modelMapper.map(category, CategoryDto.class))
				.toList();
	}

	@Override
	public CategoryDto updateCategory(CategoryDto categoryDto, int id) {
		Category category = this.repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Category", "id", id));
		category.setCategoryName(categoryDto.getCategoryName());
		category.setCategoryDescription(categoryDto.getCategoryDescription());
		this.repo.save(category);
		
		return this.modelMapper.map(category, CategoryDto.class);
	}

	@Override
	public void deleteCategory(int id) {
		Category category = this.repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Category", "id", id));
		this.repo.delete(category);
		
	}

}
