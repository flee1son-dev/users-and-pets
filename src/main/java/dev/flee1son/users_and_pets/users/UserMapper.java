package dev.flee1son.users_and_pets.users;

import dev.flee1son.users_and_pets.pets.dto.PetResponse;
import dev.flee1son.users_and_pets.users.dto.UserCreateUpdateRequest;
import dev.flee1son.users_and_pets.users.dto.UserResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserMapper {

    public User toModel(UserCreateUpdateRequest request){
        User user = new User(
                null,
                request.name(),
                request.email(),
                request.age(),
                null
        );
        return user;
    }

    public UserResponse toResponse(User user){
        List<PetResponse> petResponses = user.getPets().stream()
                .map(pet -> new PetResponse(
                        pet.getId(),
                        pet.getName(),
                        pet.getUserId()
                ))
                .toList();

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getAge(),
                petResponses
        );
    }
}
