package ru.practicum.shareit.user.service;

import ru.practicum.shareit.user.User;

import java.util.Collection;

public interface UserService {
    User create(User user);

    User update(Long id, User user);

    User findById(Long id);

    Collection<User> findAll();

    void delete(Long id);
}
