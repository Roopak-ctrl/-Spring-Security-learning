package com.springSecurity.security.service;

import com.springSecurity.security.model.UserPrincipal;
import com.springSecurity.security.model.Users;
import com.springSecurity.security.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo repo;

    @Value("${spring.security.user.name:user}")
    private String defaultUsername;

    @Value("${spring.security.user.password:password}")
    private String defaultPassword;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user = repo.findByUsername(username);

        if (user != null) {
            return new UserPrincipal(user);
        }

        if (defaultUsername.equalsIgnoreCase(username)) {
            return User.withUsername(defaultUsername)
                    .password(defaultPassword)
                    .roles("USER")
                    .build();
        }

        throw new UsernameNotFoundException("User '" + username + "' not found");
    }
}
