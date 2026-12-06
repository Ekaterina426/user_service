package ru.user.service.userservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.user.service.userservice.entity.UserEntity;

import java.util.UUID;

public interface UserRepository extends JpaRepository<UserEntity, UUID> {
}
