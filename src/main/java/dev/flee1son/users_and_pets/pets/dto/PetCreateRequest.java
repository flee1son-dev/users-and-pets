package dev.flee1son.users_and_pets.pets.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PetCreateRequest(
        @NotNull
        @Size(min = 1, max = 35)
        String name,

        @NotNull
        @Min(0)
        Long userId
) {
}
