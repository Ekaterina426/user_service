package ru.user.service.userservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.user.service.userservice.dto.UserCreateRequest;
import ru.user.service.userservice.entity.UserEntity;
import ru.user.service.userservice.service.UserService;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService service;

    @PostMapping("/create")
    public void createUser(@RequestBody UserCreateRequest request){
        service.createUser(request);
    }

    @GetMapping("/findAll")
    public List<UserEntity> findAll() { return service.findAll(); }

    @GetMapping("/findById/{id}")
    public Optional<UserEntity> findById(@PathVariable UUID id){ return service.findById(id); }
}
