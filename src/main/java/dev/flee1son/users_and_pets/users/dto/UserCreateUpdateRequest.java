package dev.flee1son.users_and_pets.users.dto;

import jakarta.validation.constraints.*;

public record UserCreateUpdateRequest(
        @NotNull
        @Size(max = 35, min = 2)
        String name,

        @NotNull
        @Email
        String email,

        @NotNull
        @Max(100)
        @Min(1)
        Integer age
) {
}
