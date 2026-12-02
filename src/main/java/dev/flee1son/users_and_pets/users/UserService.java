package dev.flee1son.users_and_pets.users;

import dev.flee1son.users_and_pets.users.dto.UserCreateUpdateRequest;
import dev.flee1son.users_and_pets.users.dto.UserResponse;
import dev.flee1son.users_and_pets.pets.PetRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PetRepository petRepository;
    private final UserMapper userMapper;
    private Long nextId;

    public UserService(UserRepository userRepository, UserMapper userMapper, PetRepository petRepository) {
        this.nextId = 0L;
        this.userRepository = userRepository;
        this.petRepository = petRepository;
        this.userMapper = userMapper;
    }

    public UserResponse createUser(UserCreateUpdateRequest userToCreate){
        User newUser = new User(
                ++nextId,
                userToCreate.name(),
                userToCreate.email(),
                userToCreate.age(),
                new ArrayList<>()
        );

        userRepository.save(newUser);

        return userMapper.toResponse(newUser);
    }

    public UserResponse findUserById(Long id){
        return userMapper.toResponse(findUserEntityById(id));
    }

    public UserResponse updateUserById(Long id, UserCreateUpdateRequest userToUpdate){
        var user = findUserEntityById(id);
        user.setName(userToUpdate.name());
        user.setAge(userToUpdate.age());
        user.setEmail(userToUpdate.email());

        userRepository.update(id, user);
        return userMapper.toResponse(user);
    }

    public void deleteUserById(Long id) {
        var user = findUserEntityById(id);
        userRepository.delete(id);
        List<Long> listPetIds = user.getPets().stream()
                .flatMap(pet -> pet.getId().describeConstable().stream())
                .toList();
        petRepository.deleteByListIds(listPetIds);
    }

    public User findUserEntityById(Long id){
        return userRepository.findById(id).orElseThrow(() -> new NoSuchElementException("User Not Found"));
    }
}
