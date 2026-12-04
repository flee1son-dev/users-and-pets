package dev.flee1son.users_and_pets.pets;

import java.util.Objects;

public class Pet {
    private final Long id;

    private String name;

    private Long userId;

    public Pet(Long id) {
        this.id = id;
    }

    public Pet(Long id, String name, Long userId) {
        this.id = id;
        this.name = name;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pet pet = (Pet) o;
        return Objects.equals(id, pet.id) && Objects.equals(userId, pet.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId);
    }
}
