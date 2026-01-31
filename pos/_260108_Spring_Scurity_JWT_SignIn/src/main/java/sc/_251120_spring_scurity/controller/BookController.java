package sc._251120_spring_scurity.controller;

import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sc._251120_spring_scurity.Book;
import sc._251120_spring_scurity.BookRepository;
import sc._251120_spring_scurity.exception.BookNotFoundException;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class BookController {

    @Autowired
    private BookRepository repository;

    @GetMapping("/hello")
    public String getHello(){
        return "Hello";
    }

    @GetMapping("/books")
    public ResponseEntity< List<Book> > getBooks(){
        return ResponseEntity.ok(repository.findAll());
    }

    // your turn: Save the Book
    @PostMapping("/books")
    public ResponseEntity<Book> newBook(@RequestBody Book newBook){
        return ResponseEntity.ok(repository.save(newBook));
    }

    // your turn: Get Book with certain id.
    @GetMapping("books/{id}")
    ResponseEntity<Book> findOne(
            @PathVariable
            @Min(1) // Validation
            Long id){
        Book b = repository
                    .findById(id)
                    .orElseThrow(() -> new BookNotFoundException(id));

        return ResponseEntity.ok(b);
    }


}
