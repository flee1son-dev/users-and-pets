package dev.flee1son.users_and_pets.pets.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PetResponse(
        @NotNull
        Long id,

        @NotNull
        @Size(max = 35, min = 1)
        String name,

        @NotNull
        @Min(0)
        Long userId
) {
}
