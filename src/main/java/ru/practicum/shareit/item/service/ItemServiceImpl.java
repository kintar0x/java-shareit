package ru.practicum.shareit.item.service;

import org.springframework.stereotype.Service;
import ru.practicum.shareit.exception.NotFoundException;
import ru.practicum.shareit.exception.ValidationException;
import ru.practicum.shareit.item.model.Item;
import ru.practicum.shareit.item.storage.ItemStorage;
import ru.practicum.shareit.user.User;
import ru.practicum.shareit.user.storage.UserStorage;

import java.util.Collection;
import java.util.Objects;

@Service
public class ItemServiceImpl implements ItemService {
    private final ItemStorage itemStorage;
    private final UserStorage userStorage;

    public ItemServiceImpl(ItemStorage itemStorage, UserStorage userStorage) {
        this.itemStorage = itemStorage;
        this.userStorage = userStorage;
    }

    @Override
    public Item create(Long ownerId, Item item) {
        User owner = userStorage.findById(ownerId);
        item.setOwner(owner);
        return itemStorage.create(item);
    }

    @Override
    public Item update(Long ownerId, Long itemId, Item updates) {
        userStorage.findById(ownerId);
        Item existing = itemStorage.findById(itemId);
        if (!Objects.equals(existing.getOwner().getId(), ownerId)) {
            throw new NotFoundException("Only the item owner can update it");
        }
        if (updates.getName() != null) {
            if (updates.getName().isBlank()) {
                throw new ValidationException("Item name must not be blank");
            }
            existing.setName(updates.getName());
        }
        if (updates.getDescription() != null) {
            if (updates.getDescription().isBlank() || updates.getDescription().length() > 2000) {
                throw new ValidationException("Item description is invalid");
            }
            existing.setDescription(updates.getDescription());
        }
        if (updates.getAvailable() != null) existing.setAvailable(updates.getAvailable());
        return itemStorage.update(existing);
    }

    @Override
    public Item findById(Long itemId) {
        return itemStorage.findById(itemId);
    }

    @Override
    public Collection<Item> findByOwnerId(Long ownerId) {
        userStorage.findById(ownerId);
        return itemStorage.findByOwnerId(ownerId);
    }

    @Override
    public Collection<Item> search(String text) {
        if (text == null || text.isBlank()) return java.util.List.of();
        return itemStorage.search(text);
    }
}
