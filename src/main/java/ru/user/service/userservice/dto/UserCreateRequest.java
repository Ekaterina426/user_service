package ru.user.service.userservice.dto;

public record UserCreateRequest(
        String name,
        String surname,
        String phone,
        String email
) {
}
