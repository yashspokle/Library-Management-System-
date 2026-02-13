package com.example.library_backend.controller;

import com.example.library_backend.model.Book;
import com.example.library_backend.service.BookService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDate;

@Controller
@RequestMapping("/")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping
    public String index(@RequestParam(value = "q", required = false) String q, Model model) {
        model.addAttribute("books", (q == null || q.isBlank()) ? service.findAll() : service.search(q));
        model.addAttribute("q", q);
        return "books/index";
    }

    @GetMapping("books/new")
    public String createForm(Model model) {
        model.addAttribute("book", new Book());
        return "books/form";
    }

    @PostMapping("books")
    public String create(@Valid @ModelAttribute Book book, BindingResult br) {
        if (br.hasErrors())
            return "books/form";
        service.save(book);
        return "redirect:/";
    }

    @GetMapping("books/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Book book = service.findById(id).orElseThrow();
        model.addAttribute("book", book);
        return "books/form";
    }

    @PostMapping("books/{id}")
    public String update(@PathVariable Long id,
            @Valid @ModelAttribute Book book,
            BindingResult br) {
        if (br.hasErrors())
            return "books/form";
        book.setId(id);
        service.save(book);
        return "redirect:/";
    }

    @PostMapping("books/{id}/delete")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/";
    }

    @GetMapping("books/{id}")
    public String view(@PathVariable Long id, Model model) {
        Book book = service.findById(id).orElseThrow();
        model.addAttribute("book", book);
        return "books/view";
    }
}
