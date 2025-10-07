package com.velislav.controller;

import com.velislav.model.Item;
import com.velislav.repository.ItemRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class ItemViewController {

    private final ItemRepository repo;

    public ItemViewController(ItemRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/items-view")
    public String viewItems(Model model) {
        model.addAttribute("items", repo.findAll());
        return "items";
    }

    @PostMapping("/items-view")
    public String addItem(@ModelAttribute Item item) {
        repo.save(item);
        return "redirect:/items-view";
    }
}
