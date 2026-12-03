package dev.flee1son.users_and_pets.users;

import dev.flee1son.users_and_pets.pets.PetService;
import dev.flee1son.users_and_pets.pets.dto.PetCreateRequest;
import dev.flee1son.users_and_pets.pets.dto.PetResponse;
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

import java.util.ArrayList;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest
class UserControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private UserService userService;
    @Autowired
    private PetService petService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    //CREATE
    @Test
    void successCreateUser() throws Exception {
        UserCreateUpdateRequest request = new UserCreateUpdateRequest(
                "some-name",
                "some-email@example.com",
                31
        );

        String userRequestJson = objectMapper.writeValueAsString(request);

        String userResponseJson = mockMvc.perform(
                post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(userRequestJson)
        )
                .andExpect(status().is(201))
                .andReturn()
                .getResponse()
                .getContentAsString();

        UserResponse userResponse = objectMapper.readValue(userResponseJson, UserResponse.class);

        Assertions.assertNotNull(userResponse.id());
        Assertions.assertEquals(userResponse.name(), request.name());
        Assertions.assertEquals(userResponse.age(), request.age());
        Assertions.assertEquals(userResponse.email(), request.email());
    }

    @Test
    void unsuccessCreateUserWhenNotValidArguments() throws Exception{
        UserCreateUpdateRequest request = new UserCreateUpdateRequest(
                null,
                "some-emailexample.com",
                104
        );

        String userRequestJson = objectMapper.writeValueAsString(request);

        mockMvc.perform(
                        post("/users")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(userRequestJson)
                )
                .andExpect(status().is(400));
    }

    //GET by ID
    @Test
    void successGetUserById() throws Exception{
        UserCreateUpdateRequest request = new UserCreateUpdateRequest(
                "some-name",
                "some-email@example.com",
                31
        );
        UserResponse response = userService.createUser(request);

        String createdResponseJson = mockMvc.perform(
                get("/users/{id}", response.id())
        )
                .andExpect(status().is(200))
                .andReturn()
                .getResponse()
                .getContentAsString();

        UserResponse createdResponse = objectMapper.readValue(createdResponseJson, UserResponse.class);

        org.assertj.core.api.Assertions.assertThat(response)
                .usingRecursiveComparison()
                .isEqualTo(createdResponse);
    }

    @Test
    void unsuccessGetUserByIdWhenNotFound() throws Exception {
        UserCreateUpdateRequest request = new UserCreateUpdateRequest(
                "some-name",
                "some-email@example.com",
                31
        );

        mockMvc.perform(
                        get("/users/{id}", Integer.MAX_VALUE)
                )
                .andExpect(status().is(404));
    }

    //UPDATE
    @Test
    void successUpdateUser() throws Exception {
        UserCreateUpdateRequest createRequest = new UserCreateUpdateRequest(
                "some-name",
                "some-email@example.com",
                31
        );
        UserResponse createResponse = userService.createUser(createRequest);

        UserCreateUpdateRequest updateRequest = new UserCreateUpdateRequest(
                "updated-name",
                "updated-email@example.com",
                43
        );

        String updateRequestJson = objectMapper.writeValueAsString(updateRequest);

        String updateResponseJson = mockMvc.perform(
                put("/users/{id}", createResponse.id())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updateRequestJson)
        )
                .andExpect(status().is(200))
                .andReturn()
                .getResponse()
                .getContentAsString();

        UserResponse updateResponse = objectMapper.readValue(updateResponseJson, UserResponse.class);

        Assertions.assertEquals(updateResponse.name(), updateRequest.name());
        Assertions.assertEquals(updateResponse.age(), updateRequest.age());
        Assertions.assertEquals(updateResponse.email(), updateRequest.email());
    }

    @Test
    void unsuccessUpdateUserWhenNotFound() throws Exception {
        UserCreateUpdateRequest updateRequest = new UserCreateUpdateRequest(
                "updated-name",
                "updated-email@example.com",
                43
        );

        String updateRequestJson = objectMapper.writeValueAsString(updateRequest);

        mockMvc.perform(
                        put("/users/{id}", Integer.MAX_VALUE)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(updateRequestJson)
                )
                .andExpect(status().is(404));
    }

    @Test
    void unsuccessUpdateUserWhenRequestNotValid() throws Exception {
        UserCreateUpdateRequest createRequest = new UserCreateUpdateRequest(
                "some-name",
                "some-email@example.com",
                31
        );
        UserResponse createResponse = userService.createUser(createRequest);

        UserCreateUpdateRequest updateRequest = new UserCreateUpdateRequest(
                "",
                "updated-email@example.com",
                43
        );

        String updateRequestJson = objectMapper.writeValueAsString(updateRequest);

        mockMvc.perform(
                        put("/users/{id}", createResponse.id())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(updateRequestJson)
                )
                .andExpect(status().is(400));
    }

    //DELETE
    @Test
    void successDeleteUser() throws Exception {
        UserResponse createResponse = userService.createUser(
                new UserCreateUpdateRequest(
                        "some-name",
                        "some-email@wxample.com",
                        34
                )
        );
        PetResponse createPetResponse = petService.createPet(
                new PetCreateRequest(
                        "some-pet-name",
                        createResponse.id()
                )
        );


        mockMvc.perform(
                        delete("/users/{id}", createResponse.id())
                )
                .andExpect(status().is(204));
        mockMvc.perform(
                        delete("/users/{id}", createResponse.id())
                )
                .andExpect(status().is(404));

        Assertions.assertThrows(
                NoSuchElementException.class, () -> petService.findPetById(createPetResponse.id())
        );
    }


}