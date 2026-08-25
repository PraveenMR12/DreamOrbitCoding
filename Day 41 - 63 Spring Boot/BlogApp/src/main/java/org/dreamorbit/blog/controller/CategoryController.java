package org.dreamorbit.blog.controller;

import java.util.List;

import org.dreamorbit.blog.payloads.ApiResponse;
import org.dreamorbit.blog.payloads.CategoryDto;
import org.dreamorbit.blog.service.CategoryService;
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
@RequestMapping("/api/category")
public class CategoryController {

	@Autowired
	private CategoryService service;
	
	@PostMapping("/create")
	public ResponseEntity<CategoryDto> createCategory(@RequestBody   CategoryDto dto){
		
		return new ResponseEntity<CategoryDto>(this.service.createCategory(dto),HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<CategoryDto> getCategoryById(@PathVariable("id") int id){
		return ResponseEntity.ok(service.getCategory(id));
	}
	
	@GetMapping("/")
	public ResponseEntity<List<CategoryDto>> getAllCategoryById(){
		return ResponseEntity.ok(service.getAllCategorys());
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<CategoryDto> updateCategory(@RequestBody CategoryDto dto, @PathVariable("id") int id){
		return ResponseEntity.ok(service.updateCategory(dto, id));
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<ApiResponse> createCategory(@PathVariable("id") int id){
		
		this.service.deleteCategory(id);
		
		return new ResponseEntity<ApiResponse>(new ApiResponse("Category deleted Successfully", true),HttpStatus.CREATED);
	}
	
}
