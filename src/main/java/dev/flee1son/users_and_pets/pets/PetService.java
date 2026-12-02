package dev.flee1son.users_and_pets.pets;

import dev.flee1son.users_and_pets.pets.dto.PetCreateRequest;
import dev.flee1son.users_and_pets.pets.dto.PetResponse;
import dev.flee1son.users_and_pets.pets.dto.PetUpdateRequest;
import dev.flee1son.users_and_pets.users.User;
import dev.flee1son.users_and_pets.users.UserService;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class PetService {
    private final PetRepository petRepository;
    private final UserService userService;
    private final PetMapper petMapper;
    private Long nextId;

    public PetService(PetRepository petRepository, UserService userService, PetMapper petMapper) {
        this.petRepository = petRepository;
        this.userService = userService;
        this.nextId = 0L;
        this.petMapper = petMapper;
    }

    public PetResponse createPet(PetCreateRequest petToCreate) {
        User user = userService.findUserEntityById(petToCreate.userId());
        Pet newPet = new Pet(
                ++nextId,
                petToCreate.name(),
                user.getId()
        );
        petRepository.save(newPet);
        user.getPets().add(newPet);

        return petMapper.toResponse(newPet);
    }

    public PetResponse findPetById(Long id) {
        return petMapper.toResponse(findPetEntityById(id));
    }


    public PetResponse updatePetById(Long id, PetUpdateRequest petToUpdate) {
        var pet = findPetEntityById(id);

        pet.setName(petToUpdate.name());

        petRepository.update(id, pet);

        return petMapper.toResponse(pet);
    }

    public void deletePetById(Long id) {
        var pet = findPetEntityById(id);
        var user = userService.findUserEntityById(pet.getUserId());
        user.getPets().remove(pet);
        petRepository.delete(id);
    }

    public Pet findPetEntityById(Long id){
        return petRepository.findById(id).orElseThrow(
                () -> new NoSuchElementException("Pet Not Found"));
    }
}
