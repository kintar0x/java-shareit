package ru.practicum.shareit.user.storage;

import org.springframework.stereotype.Repository;
import ru.practicum.shareit.exception.NotFoundException;
import ru.practicum.shareit.user.User;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

@Repository
public class UserInMemoryStorage implements UserStorage {
    private final Map<Long, User> users = new LinkedHashMap<>();
    private long nextId = 1;

    @Override
    public User create(User user) {
        user.setId(nextId++);
        users.put(user.getId(), user);
        return user;
    }

    @Override
    public User update(User user) {
        if (!users.containsKey(user.getId())) {
            throw new NotFoundException("User with id=" + user.getId() + " was not found");
        }
        users.put(user.getId(), user);
        return user;
    }

    @Override
    public User findById(Long id) {
        User user = users.get(id);
        if (user == null) {
            throw new NotFoundException("User with id=" + id + " was not found");
        }
        return user;
    }

    @Override
    public Collection<User> findAll() {
        return users.values();
    }

    @Override
    public void delete(Long id) {
        if (users.remove(id) == null) {
            throw new NotFoundException("User with id=" + id + " was not found");
        }
    }

    @Override
    public boolean existsByEmail(String email, Long excludedUserId) {
        return users.values().stream().anyMatch(user -> user.getEmail().equalsIgnoreCase(email)
                && !user.getId().equals(excludedUserId));
    }
}
