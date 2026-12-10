package ru.user.service.userservice.mapper;

import org.springframework.stereotype.Component;
import ru.user.service.userservice.dto.UserCreateRequest;
import ru.user.service.userservice.entity.UserEntity;

@Component
public class UserMapper {
    public UserEntity fromDtoToEntity(UserCreateRequest request){
        UserEntity entity = new UserEntity();

        entity.setName(request.name());
        entity.setSurname(request.surname());
        entity.setPhone(request.phone());
        entity.setEmail(request.email());

        return entity;
    }
}
