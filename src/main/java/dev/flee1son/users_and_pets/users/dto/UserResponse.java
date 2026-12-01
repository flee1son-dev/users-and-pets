package dev.flee1son.users_and_pets.users.dto;

import dev.flee1son.users_and_pets.pets.dto.PetResponse;
import jakarta.validation.constraints.*;

import java.util.List;

public record UserResponse (
        @NotNull
        @Min(1)
        Long id,

        @NotNull
        @Size(min = 2, max = 35)
        String name,

        @NotNull
        @Email
        String email,

        @NotNull
        @Min(1)
        @Max(100)
        Integer age,


        List<PetResponse> pets

){
}
