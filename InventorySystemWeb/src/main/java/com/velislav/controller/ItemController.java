package com.velislav.controller;

import com.velislav.model.Item;
import com.velislav.repository.ItemRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ItemController {
    private final ItemRepository repository;

    public ItemController(ItemRepository repository) {this.repository = repository;}

    @GetMapping("/items")
    public List<Item> getAllItems() {
        return repository.findAll();
    }

    @PostMapping("/items")
    public Item saveItem(@RequestBody Item item) {
        return repository.save(item);
    }

    @DeleteMapping("/items/{id}")
    public void deleteItem(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
