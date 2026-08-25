package org.dreamorbit.bookstore.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Random;

import org.dreamorbit.bookstore.entity.Role;
import org.dreamorbit.bookstore.entity.User;
import org.dreamorbit.bookstore.exception.InvalidCredentialsException;
import org.dreamorbit.bookstore.exception.UserNotFoundException;
import org.dreamorbit.bookstore.payload.RequestObject;
import org.dreamorbit.bookstore.payload.ResetObject;
import org.dreamorbit.bookstore.payload.ResponseObject;
import org.dreamorbit.bookstore.payload.UserDto;
import org.dreamorbit.bookstore.repository.UserRepository;
import org.dreamorbit.bookstore.security.JwtHelper;
import org.dreamorbit.bookstore.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepo;
	@Autowired
	private JwtHelper jwtHelper;
	@Autowired
	private ModelMapper modelMapper;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private AuthenticationManager authenticationManager;
	@Autowired
	JavaMailSender mailSender;
	
	private String mail = "ghost.ps.2010@gmail.com";
	private int otp;
	private String resetEmail;
	
	@Override
	public UserDto signInUser(UserDto userdto) {
		User userPresent = userRepo.findByEmail(userdto.getEmail()).orElse(null);
		if(userPresent!=null) {
			throw new InvalidCredentialsException("Email", "Email already present!");
		}
		User user = this.modelMapper.map(userdto, User.class);
		user.setCreatedDate(new Date());
		user.setModifiedDate(new Date());
		user.setPassword(passwordEncoder.encode(userdto.getPassword()));
		user.setRole(Role.USER);
		User savedUser = userRepo.save(user);
//		System.out.println(userdto.getPassword());

		
		return this.modelMapper.map(savedUser, UserDto.class);
	}

	@Override
	public ResponseObject loginUser(RequestObject req) {
		try {
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
		}catch (Exception e) {
			throw new BadCredentialsException("Invalid Credentials");
		}
		User user = userRepo.findByEmail(req.getEmail()).orElseThrow(()->new UserNotFoundException("email", req.getEmail()));
		ResponseObject response = new ResponseObject();
		response.setToken(jwtHelper.generateToken(user));
		response.setEmail(user.getEmail());
		return response;
	}

	@Override
	public UserDto updateUser(UserDto userDto) {
		User user = userRepo.findByEmail(userDto.getEmail()).orElseThrow(()->new UserNotFoundException("Email", userDto.getEmail()));
		user.setFullName(userDto.getFullName());
		user.setEmail(userDto.getEmail());
		user.setPassword(passwordEncoder.encode(userDto.getPassword()));
		user.setPhoneNumber(userDto.getPhoneNumber());
		user.setModifiedDate(new Date());
		User updatedUser = userRepo.save(user);
		return this.modelMapper.map(updatedUser , UserDto.class);
	}

	@Override
	public void forgotPassword(String email) {
		otp = new Random().nextInt(999999);
		SimpleMailMessage message = new SimpleMailMessage();
		User user = userRepo.findByEmail(email).orElseThrow(()->new UserNotFoundException("Email", email));
		this.resetEmail = user.getEmail();
		message.setTo(email);
		message.setFrom(this.mail);
		message.setText(String.format("The otp for reset password is: %06d",otp));
		message.setSubject("Reset the Password");
		
		mailSender.send(message);

	}

	@Override
	public UserDto resetPassword(ResetObject reset) {
		if(this.otp !=Integer.valueOf(reset.getOtp()) || this.otp == 0) {
			throw new InvalidCredentialsException("invalid otp", Integer.toString(otp));
		}
		
		User user = userRepo.findByEmail(this.resetEmail).orElseThrow(()-> new UserNotFoundException("email", this.resetEmail));
		user.setPassword(passwordEncoder.encode(reset.getNewPassword()));
		user.setModifiedDate(new Date());
		
		User updatedUser = userRepo.save(user);
		this.resetEmail =null;
		this.otp = 0;
		return modelMapper.map(updatedUser, UserDto.class);

	}

	@Override
	public UserDto findById(int id) {
		User user = userRepo.findById(id).orElseThrow(()->new UserNotFoundException("id", Integer.toString(id)));
		return modelMapper.map(user, UserDto.class);
	}

	@Override
	public void deleteByEmail(String email) {
		User user = userRepo.findByEmail(email).orElseThrow(()->new UserNotFoundException("id", email));
		userRepo.delete(user);

	}

	@Override
	public List<UserDto> findAllUser() {
		List<User> users = userRepo.findAll();
		List<UserDto> dtos = users.stream()
				.map(user->modelMapper.map(user, UserDto.class))
				.toList();
		return dtos;
	}

	@Override
	public UserDto findByEmail(String email) {
	
		return modelMapper.map(this.userRepo.findByEmail(email), UserDto.class);
	}

	

}
