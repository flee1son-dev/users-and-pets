package dev.flee1son.users_and_pets.pets;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class PetRepository {
    private final Map<Long, Pet> petMap = new HashMap<Long, Pet>();

    public void save(Pet petToSave){
        petMap.put(petToSave.getId(), petToSave);
    }

    public void delete(Long id){
        petMap.remove(id);
    }

    public void update(Long id, Pet petToUpdate){
        petMap.put(id, petToUpdate);
    }

    public List<Pet> findAll(){
        return petMap.values().stream().toList();
    }

    public Optional<Pet> findById(Long id){
        return Optional.ofNullable(petMap.get(id));
    }

    public void deleteByListIds(List<Long> listIds){
        listIds.forEach(petMap.keySet()::remove);
    }
}
