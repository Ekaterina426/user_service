package ru.user.service.userservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.user.service.userservice.dto.UserCreateRequest;
import ru.user.service.userservice.entity.UserEntity;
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
        return repository.findById(userId);
    }
}
