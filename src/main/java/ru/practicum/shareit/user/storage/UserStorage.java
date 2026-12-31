package ru.practicum.shareit.user.storage;

import ru.practicum.shareit.user.User;

import java.util.Collection;

public interface UserStorage {
    User create(User user);

    User update(User user);

    User findById(Long id);

    Collection<User> findAll();

    void delete(Long id);

    boolean existsByEmail(String email, Long excludedUserId);
}
