package org.dreamorbit.blog.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.dreamorbit.blog.entities.User;
import org.dreamorbit.blog.exception.ResourceNotFoundException;
import org.dreamorbit.blog.payloads.UserDto;
import org.dreamorbit.blog.repository.UsersRepository;
import org.dreamorbit.blog.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UsersRepository repo;
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public UserDto createUser(UserDto userDto) {
		
		User user = this.modelMapper.map(userDto, User.class);
		User savedUser = repo.save(user);
		
		return this.modelMapper.map(savedUser, UserDto.class);
	}

	@Override
	public UserDto updateUser(UserDto dto, Integer userId) {
		User user = repo.findById(userId)
				.orElseThrow(()->new ResourceNotFoundException("User", "Id", userId));
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		user.setPassword(dto.getPassword());
		user.setAbout(dto.getAbout());
		
		User updatedUser = repo.save(user);
		return this.modelMapper.map(updatedUser, UserDto.class);
	}

	@Override
	public UserDto getUserById(Integer userId) {
		User user = repo.findById(userId)
				.orElseThrow(()->new ResourceNotFoundException("User", "Id", userId));
		return this.modelMapper.map(user, UserDto.class);
	}

	@Override
	public List<UserDto> getAllUsers() {
		List<User> users = repo.findAll();
		List<UserDto> userDtos = users.stream()
				.map(e->this.modelMapper.map(e, UserDto.class))
				.collect(Collectors.toList());
		return userDtos;
	}

	@Override
	public void deleteUser(Integer userId) {
		
		User user = repo.findById(userId)
				.orElseThrow(()->new ResourceNotFoundException("User", "Id", userId));
		repo.delete(user);

	}
	
	
//	private User dtoToUser(UserDto dto) {
//		User user = new User();
//		user.setId(dto.getId());
//		user.setName(dto.getName());
//		user.setEmail(dto.getEmail());
//		user.setPassword(dto.getPassword());
//		user.setAbout(dto.getAbout());
//		
//		return user;
//	}
//	private UserDto userToDto(User user) {
//		UserDto dto = new UserDto();
//		dto.setId(user.getId());
//		dto.setName(user.getName());
//		dto.setEmail(user.getEmail());
//		dto.setPassword(user.getPassword());
//		dto.setAbout(user.getAbout());
//		
//		return dto;
//	}

}
