package pettopia.api.com.security;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import pettopia.api.com.entities.AdminUser;
import pettopia.api.com.repository.AdminUserRepository;

import java.util.List;

public class AdminUserDetailsService implements UserDetailsService {

    private final AdminUserRepository repo;

    public AdminUserDetailsService(AdminUserRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AdminUser user = repo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Admin user not found"));

        if (user.getStatus() != AdminUser.Status.active) {
            throw new UsernameNotFoundException("Account inactive");
        }

        // Spring expects ROLE_ prefix for hasRole(...)
        String role = "ROLE_" + user.getRole().name(); // admin/manager/staff

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPasswordHash(),
                List.of(new SimpleGrantedAuthority(role))
        );
    }
}