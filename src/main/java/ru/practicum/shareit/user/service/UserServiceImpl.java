package ru.practicum.shareit.user.service;

import org.springframework.stereotype.Service;
import ru.practicum.shareit.exception.ValidationException;
import ru.practicum.shareit.exception.DuplicateEmailException;
import ru.practicum.shareit.user.User;
import ru.practicum.shareit.user.storage.UserStorage;

import java.util.Collection;

@Service
public class UserServiceImpl implements UserService {
    private final UserStorage storage;

    public UserServiceImpl(UserStorage storage) {
        this.storage = storage;
    }

    @Override
    public User create(User user) {
        validate(user);
        checkEmail(user.getEmail(), null);
        return storage.create(user);
    }

    @Override
    public User update(Long id, User user) {
        User old = storage.findById(id);
        if (user.getName() == null) user.setName(old.getName());
        if (user.getEmail() == null) user.setEmail(old.getEmail());
        validate(user);
        checkEmail(user.getEmail(), id);
        user.setId(id);
        return storage.update(user);
    }

    private void validate(User user) {
        if (user.getName() == null || user.getName().isBlank()) {
            throw new ValidationException("User name must not be blank");
        }
        if (user.getEmail() == null || user.getEmail().isBlank()
                || !user.getEmail().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new ValidationException("Email must be valid");
        }
    }

    private void checkEmail(String email, Long excludedId) {
        if (storage.existsByEmail(email, excludedId)) {
            throw new DuplicateEmailException("Email " + email + " is already in use");
        }
    }

    @Override
    public User findById(Long id) {
        return storage.findById(id);
    }

    @Override
    public Collection<User> findAll() {
        return storage.findAll();
    }

    @Override
    public void delete(Long id) {
        storage.delete(id);
    }
}
