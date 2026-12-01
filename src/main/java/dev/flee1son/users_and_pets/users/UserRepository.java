package dev.flee1son.users_and_pets.users;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class UserRepository {
    private final Map<Long, User> userMap = new HashMap<Long, User>();

    public void save(User userToSave){
            userMap.put(userToSave.getId(), userToSave);
    }

    public void delete(Long userId){
        userMap.remove(userId);
    }

    public Optional<User> findById(Long userId){
        return Optional.ofNullable(userMap.get(userId));
    }

    public List<User> findAll(){
        return userMap.values().stream().toList();
    }

    public void update(Long userId, User userToUpdate){
        userMap.put(userId, userToUpdate);
    }
}
