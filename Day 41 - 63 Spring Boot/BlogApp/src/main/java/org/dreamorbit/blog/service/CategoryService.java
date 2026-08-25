package org.dreamorbit.blog.service;

import java.util.List;

import org.dreamorbit.blog.payloads.CategoryDto;

public interface CategoryService {

	public CategoryDto createCategory(CategoryDto categoryDto);
	
	public CategoryDto getCategory(int id);
	
	public List<CategoryDto> getAllCategorys();
	
	public CategoryDto updateCategory(CategoryDto categoryDto, int id);
	
	public void deleteCategory(int id);
	
}
