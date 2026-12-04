package dev.flee1son.users_and_pets.pets;

import dev.flee1son.users_and_pets.pets.dto.PetCreateRequest;
import dev.flee1son.users_and_pets.pets.dto.PetResponse;
import dev.flee1son.users_and_pets.pets.dto.PetUpdateRequest;
import dev.flee1son.users_and_pets.users.UserService;
import dev.flee1son.users_and_pets.users.dto.UserCreateUpdateRequest;
import dev.flee1son.users_and_pets.users.dto.UserResponse;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest
class PetControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private UserService userService;
    @Autowired
    private PetService petService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    //CREATE
    @Test
    void successCreatePet() throws Exception {
        UserResponse userCreateResponse =
                userService.createUser(
                        new UserCreateUpdateRequest(
                                "some-name",
                                "some-email@example.com",
                                34
                        )
                );

        PetCreateRequest petCreateRequest =
                new PetCreateRequest(
                        "some-pet-name",
                        userCreateResponse.id()
                );

        String petCreateRequestJson = objectMapper.writeValueAsString(petCreateRequest);

        String petCreateResponseJson = mockMvc.perform(
                post("/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(petCreateRequestJson)
        )
                .andExpect(status().is(201))
                .andReturn()
                .getResponse()
                .getContentAsString();

        PetResponse petCreateResponse = objectMapper.readValue(petCreateResponseJson, PetResponse.class);

        Assertions.assertFalse(
                userService.findUserById(userCreateResponse.id()).pets().isEmpty(),
                "The pet entity was not passed into the user arguments."
        );
        Assertions.assertEquals(petCreateResponse.name(), petCreateRequest.name());
        Assertions.assertEquals(petCreateResponse.userId(), petCreateRequest.userId());
        Assertions.assertEquals(petCreateResponse.userId(), userCreateResponse.id());
    }

    @Test
    void unsuccessCreatePetWhenUserNotFound() throws Exception {
        PetCreateRequest petCreateRequest =
                new PetCreateRequest(
                        "some-pet-name",
                        Long.MAX_VALUE
                );

        String petCreateRequestJson = objectMapper.writeValueAsString(petCreateRequest);

        mockMvc.perform(
                        post("/pets")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(petCreateRequestJson)
                )
                .andExpect(status().is(404));
    }

    @Test
    void unsuccessCreatePetWhenRequestNotValid() throws Exception {
        UserResponse userCreateResponse =
                userService.createUser(
                        new UserCreateUpdateRequest(
                                "some-name",
                                "some-email@example.com",
                                34
                        )
                );

        PetCreateRequest petCreateRequest =
                new PetCreateRequest(
                        null,
                        userCreateResponse.id()
                );

        String petCreateRequestJson = objectMapper.writeValueAsString(petCreateRequest);

        mockMvc.perform(
                        post("/pets")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(petCreateRequestJson)
                )
                .andExpect(status().is(400));
    }

    //GET by ID
    @Test
    void successGetPetById() throws Exception {
        UserResponse userCreateResponse =
                userService.createUser(
                        new UserCreateUpdateRequest(
                                "some-name",
                                "some-email@example.com",
                                34
                        )
                );

        PetResponse petResponse = petService.createPet(
                new PetCreateRequest(
                        "some-pet-name",
                        userCreateResponse.id()
                )
        );


        mockMvc.perform(
                get("/pets/{id}", petResponse.id())
        )
                .andExpect(status().is(200));
    }

    @Test
    void unsuccessGetPetByIdWhenPetNotFound() throws Exception {
        mockMvc.perform(
                get("/pets/{id}", Integer.MAX_VALUE)
        )
                .andExpect(status().is(404));
    }

    //UPDATE
    @Test
    void successUpdatePet() throws Exception {
        UserResponse userCreateResponse =
                userService.createUser(
                        new UserCreateUpdateRequest(
                                "some-name",
                                "some-email@example.com",
                                34
                        )
                );

        PetResponse petResponse = petService.createPet(
                new PetCreateRequest(
                        "some-pet-name",
                        userCreateResponse.id()
                )
        );

        PetUpdateRequest petUpdateRequest = new PetUpdateRequest(
                "updated-name"
        );

        String petUpdateRequestJson = objectMapper.writeValueAsString(petUpdateRequest);

        String petUpdateResponseJson = mockMvc.perform(
                put("/pets/{id}", petResponse.id())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(petUpdateRequestJson)
        )
                .andExpect(status().is(200))
                .andReturn()
                .getResponse()
                .getContentAsString();

        PetResponse petUpdateResponse = objectMapper.readValue(petUpdateResponseJson, PetResponse.class);

        Assertions.assertEquals(petUpdateResponse.name(), petUpdateRequest.name());
    }

    @Test
    void unsuccessUpdatePetWhenRequestNotValid() throws Exception {
        UserResponse userCreateResponse =
                userService.createUser(
                        new UserCreateUpdateRequest(
                                "some-name",
                                "some-email@example.com",
                                34
                        )
                );

        PetResponse petResponse = petService.createPet(
                new PetCreateRequest(
                        "some-pet-name",
                        userCreateResponse.id()
                )
        );

        PetUpdateRequest petUpdateRequest = new PetUpdateRequest(
                ""
        );

        String petUpdateRequestJson = objectMapper.writeValueAsString(petUpdateRequest);

        mockMvc.perform(
                        put("/pets/{id}", petResponse.id())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(petUpdateRequestJson)
                )
                .andExpect(status().is(400));
    }

    @Test
    void successDeletePet() throws Exception{
        UserResponse userCreateResponse =
                userService.createUser(
                        new UserCreateUpdateRequest(
                                "some-name",
                                "some-email@example.com",
                                34
                        )
                );

        PetResponse petResponse = petService.createPet(
                new PetCreateRequest(
                        "some-pet-name",
                        userCreateResponse.id()
                )
        );

        mockMvc.perform(
                delete("/pets/{id}", petResponse.id())
        )
                .andExpect(status().is(204));
        mockMvc.perform(
                        delete("/pets/{id}", petResponse.id())
                )
                .andExpect(status().is(404));

        Assertions.assertTrue(
                userService.findUserById(userCreateResponse.id()).pets().isEmpty(),
                "The pet entity was not deleted into the user arguments."
        );
    }




}