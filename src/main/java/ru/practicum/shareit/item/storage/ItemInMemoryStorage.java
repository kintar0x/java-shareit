package ru.practicum.shareit.item.storage;

import org.springframework.stereotype.Repository;
import ru.practicum.shareit.exception.NotFoundException;
import ru.practicum.shareit.item.model.Item;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

@Repository
public class ItemInMemoryStorage implements ItemStorage {
    private final Map<Long, Item> items = new LinkedHashMap<>();
    private long nextId = 1;

    @Override
    public Item create(Item item) {
        item.setId(nextId++);
        items.put(item.getId(), item);
        return item;
    }

    @Override
    public Item update(Item item) {
        if (!items.containsKey(item.getId())) {
            throw new NotFoundException("Item with id=" + item.getId() + " was not found");
        }
        items.put(item.getId(), item);
        return item;
    }

    @Override
    public Item findById(Long id) {
        Item item = items.get(id);
        if (item == null) throw new NotFoundException("Item with id=" + id + " was not found");
        return item;
    }

    @Override
    public Collection<Item> findByOwnerId(Long ownerId) {
        return items.values().stream().filter(item -> item.getOwner().getId().equals(ownerId)).toList();
    }

    @Override
    public Collection<Item> search(String text) {
        String query = text.toLowerCase(Locale.ROOT);
        return items.values().stream()
                .filter(item -> Boolean.TRUE.equals(item.getAvailable()))
                .filter(item -> item.getName().toLowerCase(Locale.ROOT).contains(query)
                        || item.getDescription().toLowerCase(Locale.ROOT).contains(query))
                .toList();
    }
}
