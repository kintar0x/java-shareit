package ru.practicum.shareit.item.storage;

import ru.practicum.shareit.item.model.Item;

import java.util.Collection;

public interface ItemStorage {
    Item create(Item item);

    Item update(Item item);

    Item findById(Long id);

    Collection<Item> findByOwnerId(Long ownerId);

    Collection<Item> search(String text);
}
