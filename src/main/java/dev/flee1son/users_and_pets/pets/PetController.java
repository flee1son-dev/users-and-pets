package dev.flee1son.users_and_pets.pets;

import dev.flee1son.users_and_pets.pets.dto.PetCreateRequest;
import dev.flee1son.users_and_pets.pets.dto.PetResponse;
import dev.flee1son.users_and_pets.pets.dto.PetUpdateRequest;
import dev.flee1son.users_and_pets.users.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pets")
public class PetController {
    private final Logger log = LoggerFactory.getLogger(PetController.class);

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @PostMapping("")
    public ResponseEntity<PetResponse> createPet(
            @Valid @RequestBody PetCreateRequest request
            ){
        log.info("Called method createPet: request={}", request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(petService.createPet(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PetResponse> getPetById(
            @PathVariable("id") Long id
    ){
        log.info("Called method getPetById: id={}", id);

        return ResponseEntity.status(HttpStatus.OK)
                .body(petService.findPetById(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<PetResponse> updatePet(
            @PathVariable("id") Long id,
            @Valid @RequestBody PetUpdateRequest request
            ){
        log.info("Called method updatePet: id={}, request={}", id, request);

        return ResponseEntity.status(HttpStatus.OK).body(petService.updatePetById(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePet(
            @PathVariable("id") Long id
    ){
        log.info("Called method deletePet: id={}", id);
        petService.deletePetById(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


}
