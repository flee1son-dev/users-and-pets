package dev.flee1son.users_and_pets.pets;

import dev.flee1son.users_and_pets.pets.dto.PetCreateRequest;
import dev.flee1son.users_and_pets.pets.dto.PetResponse;
import dev.flee1son.users_and_pets.pets.dto.PetUpdateRequest;
import org.springframework.stereotype.Component;

@Component
public class PetMapper {

    public Pet toModel(PetCreateRequest request){

        return new Pet(
                null,
                request.name(),
                request.userId()
        );
    }

    public Pet toModel(PetUpdateRequest request){
        return new Pet(
                null,
                request.name(),
                null
        );
    }

    public PetResponse toResponse(Pet pet){
        return new PetResponse(
                pet.getId(),
                pet.getName(),
                pet.getUserId()
        );
    }
}
