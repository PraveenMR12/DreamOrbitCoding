package org.dreamorbit.bookstore.security;

import java.io.IOException;

import org.apache.commons.lang3.StringUtils;
import org.dreamorbit.bookstore.service.JwtFilterService;
import org.dreamorbit.bookstore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter  extends OncePerRequestFilter{
	
	@Autowired
    private JwtHelper jwtHelper;
  
  @Autowired
  private JwtFilterService userService;

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

	  		//Authorization = Bearer 2352345235sdfrsfgsdfsdf
	      String requestHeader = request.getHeader("Authorization");
	      System.out.println("Hii");
	
	      System.out.println(requestHeader);
	      String username = null;
	      String jwtToken = null;
	      
	      if(StringUtils.isEmpty(requestHeader) || !StringUtils.startsWith(requestHeader, "Bearer"))
	      {
	      	filterChain.doFilter(request, response);
	      	return;
	      }
		jwtToken = requestHeader.substring(7);
		username = this.jwtHelper.extractUserName(jwtToken);


      if (StringUtils.isNotEmpty(username) && SecurityContextHolder.getContext().getAuthentication() == null) {


          //fetch user detail from username
          UserDetails userDetails = userService.userDetailsService().loadUserByUsername(username);
          Boolean validateToken = this.jwtHelper.isTokenValid(jwtToken, userDetails);
          if (validateToken) {

          	//set the authentication
          	SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
            UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
            token.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
          	securityContext.setAuthentication(token);
          	SecurityContextHolder.setContext(securityContext);
          	
             
//              UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
//              token.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//              SecurityContextHolder.getContext().setAuthentication(token);


          }


      }

      filterChain.doFilter(request, response);


  }

}
