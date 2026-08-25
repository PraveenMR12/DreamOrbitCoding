package org.dreamorbit.blog.payloads;

import java.util.Date;

import org.dreamorbit.blog.entities.Category;
import org.dreamorbit.blog.entities.User;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class PostDto {

	private int postId;
	private String title;
	private String content;
	private String imageName;
	private Date addedDate;
	
	private int userId;
	private int categoryId;
	
	private Category category;
	private User user;
	
}

