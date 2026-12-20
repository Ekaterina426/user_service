package ru.user.service.userservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.user.service.userservice.dto.UserCreateRequest;
import ru.user.service.userservice.dto.UserUpdateRequest;
import ru.user.service.userservice.entity.UserEntity;
import ru.user.service.userservice.exception.UserNotFoundException;
import ru.user.service.userservice.mapper.UserMapper;
import ru.user.service.userservice.repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repository;
    private final UserMapper mapper;

    public void createUser(UserCreateRequest request){
        UserEntity entity = mapper.fromDtoToEntity(request);
        repository.save(entity);
    }

    public List<UserEntity> findAll(){
        return repository.findAll();
    }

    public Optional<UserEntity> findById(UUID userId){
        return Optional.of(repository.findById(userId).orElseThrow(() -> new UserNotFoundException("Пользователь не найден")));
    }

    public void deleteById(UUID userId){
      repository.deleteById(userId);
    }

    public Optional<UserEntity> updateEmail(UUID userId, UserUpdateRequest request){
      UserEntity entity = repository.findById(userId).orElseThrow(() -> new UserNotFoundException("Пользователь не найден"));
        entity.setEmail(request.email());
        return Optional.of(entity);
    }
}
