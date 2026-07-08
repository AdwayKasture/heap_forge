package com.example.heapforge;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class User {
    private final int id;
    private String name;
    private String email;
    private Role role;
    private boolean active;
    private long createdAt;
    private double score;

    private Address address;
    private String[] tags;
    private byte[] payload;

    private final List<String> notes = new ArrayList<>();
    private final Map<String, String> metadata = new HashMap<>();

    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = Role.USER;
        this.active = true;
        this.createdAt = Instant.now().toEpochMilli();
        this.score = Math.random() * 100.0;
        this.tags = new String[] { "java", "heap", "test" };
        this.payload = new byte[256];
        for (int i = 0; i < payload.length; i++) {
            payload[i] = (byte) (i % 256);
        }
        this.metadata.put("source", "heapforge");
        this.metadata.put("version", "1");
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String[] getTags() {
        return tags;
    }

    public void setTags(String[] tags) {
        this.tags = tags;
    }

    public byte[] getPayload() {
        return payload;
    }

    public void setPayload(byte[] payload) {
        this.payload = payload;
    }

    public List<String> getNotes() {
        return notes;
    }

    public Map<String, String> getMetadata() {
        return metadata;
    }

    public void addNote(String note) {
        notes.add(note);
    }

    public void putMetadata(String key, String value) {
        metadata.put(key, value);
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', email='" + email + "', role=" + role + ", active=" + active + "}";
    }
}
