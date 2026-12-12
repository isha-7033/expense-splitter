package com.example.library;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookRepository repo;

    public BookController(BookRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Book> all() { return repo.findAll(); }

    @PostMapping
    public Book add(@Valid @RequestBody Book book) { return repo.save(book); }

    @PostMapping("/{id}/issue")
    public Book issue(@PathVariable Long id, @RequestParam String student) {
        Book book = find(id);
        if (book.getIssuedTo() != null || student.isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot issue this book");
        book.setIssuedTo(student);
        return repo.save(book);
    }

    @PostMapping("/{id}/return")
    public Book giveBack(@PathVariable Long id) {
        Book book = find(id);
        book.setIssuedTo(null);
        return repo.save(book);
    }

    private Book find(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
