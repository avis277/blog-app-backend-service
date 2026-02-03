package com.springboot.blog.config;

import com.springboot.blog.security.CustomUserDetailsService;
import com.springboot.blog.security.JwtAuthenticationEntryPoint;
import com.springboot.blog.security.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)					//annotation to provide method level security
public class SecurityConfig {
	private UserDetailsService userDetailsService;
	private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;			//this class will execute whenever an unauthorize user try to access the protected resource
	private JwtAuthenticationFilter authenticationFilter;			//we want this jwt authentication filter to work earlier than spring security filter
	public SecurityConfig(UserDetailsService userDetailsService,
						  JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint,
						  JwtAuthenticationFilter authenticationFilter) {
		this.userDetailsService = userDetailsService;
		this.jwtAuthenticationEntryPoint = jwtAuthenticationEntryPoint;
		this.authenticationFilter = authenticationFilter;
	}

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();					//this class has a method encode which we are using to encode password
		}
	
	 @Bean
     public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

		 http.csrf()
	      .disable()
	      .authorizeHttpRequests((authorize)->
				  //authorize.anyRequest().authenticated()
				  authorize.requestMatchers(HttpMethod.GET,"/api/v1/**").permitAll()		//IMP:- we are going to permit all the get requests, but we have protected post put and delete method in controller class by using @PreAuthorize annotation
						  .requestMatchers("/api/v1/auth/**").permitAll()
						  .anyRequest().authenticated()
		  ).exceptionHandling(ex -> ex
						 .authenticationEntryPoint(jwtAuthenticationEntryPoint))
				 .sessionManagement(session -> session
						 .sessionCreationPolicy(SessionCreationPolicy.STATELESS));

			http.addFilterBefore(authenticationFilter, UsernamePasswordAuthenticationFilter.class);  //means authentication filter should be activated before username password filter

				 //.httpBasic(Customizer.withDefaults());		//as we are using our own login restapi so we will not use httpBasic auth
		 	return http.build();	
	 }

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
		return authConfig.getAuthenticationManager();
	}

	 //the password we provided in UserDetails is in string  but spring security expects it in encoded format so using BCryptPasswordencoder
//	 @Bean				//this method returns InMemoryUserDetailsManager object so in order to convert it to spring object using @Bean annotation
//	protected UserDetailsService userDetailsService() {
//		UserDetails avishkar =  User.builder().username("avishkar").password(passwordEncoder().encode("password")).roles("USER").build();
//		UserDetails admin = User.builder().username("admin").password(passwordEncoder().encode("admin")).roles("ADMIN").build();
//		return new InMemoryUserDetailsManager(avishkar,admin);
//	}


}
