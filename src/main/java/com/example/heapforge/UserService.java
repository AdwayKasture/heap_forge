package com.example.heapforge;

import java.util.Collection;

public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User create(String name, String email) {
        return repository.create(name, email);
    }

    public User get(int id) {
        return repository.findById(id);
    }

    public Collection<User> list() {
        return repository.findAll();
    }

    public User update(int id, String name, String email) {
        User existing = repository.findById(id);
        if (existing == null) {
            return null;
        }
        existing.setName(name);
        existing.setEmail(email);
        return repository.update(existing);
    }

    public boolean delete(int id) {
        return repository.delete(id);
    }

    public int count() {
        return repository.count();
    }

    public void seed(int count) {
        String[] cities = { "New York", "London", "Tokyo", "Berlin", "Sydney" };
        for (int i = 0; i < count; i++) {
            User user = repository.create("User-" + i, "user" + i + "@example.com");
            user.setRole(i % 3 == 0 ? Role.ADMIN : i % 3 == 1 ? Role.USER : Role.GUEST);
            user.setAddress(new Address(
                (i * 123) + " Main St",
                cities[i % cities.length],
                String.valueOf(10000 + i % 90000)
            ));
            user.addNote("Created at index " + i);
            user.putMetadata("index", String.valueOf(i));
            user.setPayload(new byte[512 + (i % 1024)]);
        }
    }
}
