package com.example.heapforge;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class UserRepository {
    private final ConcurrentHashMap<Integer, User> users = new ConcurrentHashMap<>();
    private final AtomicInteger nextId = new AtomicInteger(1);

    public User create(String name, String email) {
        int id = nextId.getAndIncrement();
        User user = new User(id, name, email);
        users.put(id, user);
        return user;
    }

    public User findById(int id) {
        return users.get(id);
    }

    public Collection<User> findAll() {
        return users.values();
    }

    public User update(User user) {
        if (!users.containsKey(user.getId())) {
            return null;
        }
        users.put(user.getId(), user);
        return user;
    }

    public boolean delete(int id) {
        return users.remove(id) != null;
    }

    public int count() {
        return users.size();
    }

    public void clear() {
        users.clear();
        nextId.set(1);
    }
}
