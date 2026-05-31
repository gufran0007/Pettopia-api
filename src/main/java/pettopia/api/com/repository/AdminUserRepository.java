package pettopia.api.com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pettopia.api.com.entities.AdminUser;

import java.util.Optional;

public interface AdminUserRepository extends JpaRepository<AdminUser, Integer> {
    Optional<AdminUser> findByUsername(String username);
}