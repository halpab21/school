package org.example.springsecurity;

import jakarta.validation.constraints.Min;
import jakarta.websocket.server.PathParam;
import org.example.springsecurity.exceptions.BookNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class BookController {
    @Autowired
    private BookRepository bookRepository;

     @GetMapping("/hello")
    public String getHello() {
         return "Hello";
    }

    @GetMapping("/books")
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookRepository.findAll());
    }

    @PostMapping("/book")
    public ResponseEntity<Book> saveBook(@RequestBody Book book) {
         return ResponseEntity.ok(bookRepository.save(book));
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<Book> findOne(
            @PathVariable
            @Min(1) Long id
    ) {
         Book b = bookRepository.findById(id)
                 .orElseThrow(() -> new BookNotFoundException(id));

        return ResponseEntity.ok(b);

    }
}
