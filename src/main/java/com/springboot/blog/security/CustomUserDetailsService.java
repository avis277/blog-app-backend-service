package com.springboot.blog.security;

import com.springboot.blog.model.Role;
import com.springboot.blog.model.User;
import com.springboot.blog.repository.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;
@Service
public class CustomUserDetailsService implements UserDetailsService {
    private UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException { //loadUserByUsername() method returns User class from Spring security.
       User user =  userRepository.findByUsernameOrEmail(usernameOrEmail,usernameOrEmail)
        .orElseThrow(() -> new UsernameNotFoundException("User not found with username or email: "+usernameOrEmail));
        //we have to return User provide by spring security so convert User entity object to it
        //We just need to fill the User class (User class from Spring security) object with email, password, and roles, Spring security will use this User class object while authenticating the user (When the client call login API)
        //convert set of roles into granted authorities becoz we need to give roles along with User object
        Set<GrantedAuthority> authorities = user.getRoles().stream().map((role)->
                new SimpleGrantedAuthority(role.getName())).collect(Collectors.toSet());
        return new org.springframework.security.core.userdetails.User(user.getEmail(),
                user.getPassword(),authorities);
    }


}
