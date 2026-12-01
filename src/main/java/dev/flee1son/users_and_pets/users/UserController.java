package dev.flee1son.users_and_pets.users;

import dev.flee1son.users_and_pets.users.dto.UserCreateUpdateRequest;
import dev.flee1son.users_and_pets.users.dto.UserResponse;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private final Logger log = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("")
    public ResponseEntity<UserResponse> createUser(
            @Valid @RequestBody UserCreateUpdateRequest request
    ){
        log.info("Called method createUser: request={}",request);

        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(
            @PathVariable("id") Long id
    ) {
        log.info("Called method getUserById: id={}", id);

        return ResponseEntity.status(HttpStatus.OK)
                .body(userService.findUserById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable("id") Long id,
            @Valid @RequestBody UserCreateUpdateRequest request
    ){
        log.info("Called method updateUser: id={}, request={}", id, request);

        return ResponseEntity.status(HttpStatus.OK)
                .body(userService.updateUserById(id, request));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteUser(
            @PathVariable("id") Long id
    ){
        log.info("Called method deleteUser: id={}", id);

        userService.deleteUserById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}

