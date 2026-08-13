package com.bookstore.bookservice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookstore.bookservice.dto.BookRequestDTO;
import com.bookstore.bookservice.dto.BookResponseDTO;
import com.bookstore.bookservice.model.Book;
import com.bookstore.bookservice.repository.BookRepository;

@Service
public class BookService {

	@Autowired
    private BookRepository bookRepository;
    public BookResponseDTO createBook(BookRequestDTO requestDTO) {
        Book book = new Book();
        book.setTitle(requestDTO.getTitle());
        book.setAuthorName(requestDTO.getAuthorName());
        book.setPrice(requestDTO.getPrice());
        book.setQuantity(requestDTO.getQuantity());
        Book savedBook = bookRepository.save(book);
        return mapToResponseDTO(savedBook);
    }
    public BookResponseDTO getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
        return mapToResponseDTO(book);
    }
    public List<BookResponseDTO> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }
    public BookResponseDTO updateBook(Long id, BookRequestDTO requestDTO) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
        book.setTitle(requestDTO.getTitle());
        book.setAuthorName(requestDTO.getAuthorName());
        book.setPrice(requestDTO.getPrice());
        book.setQuantity(requestDTO.getQuantity());
        Book updatedBook = bookRepository.save(book);
        return mapToResponseDTO(updatedBook);
    }
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("Book not found with id: " + id);
        }
        bookRepository.deleteById(id);
    }
    // Reduces stock when an order is placed (used by Order Service via Feign)
    public BookResponseDTO reduceStock(Long id, Integer quantity) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
        if (book.getQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock for book: " + book.getTitle());
        }
        book.setQuantity(book.getQuantity() - quantity);
        Book updatedBook = bookRepository.save(book);
        return mapToResponseDTO(updatedBook);
    }
    private BookResponseDTO mapToResponseDTO(Book book) {
        return new BookResponseDTO(
                book.getId(),
                book.getTitle(),
                book.getAuthorName(),
                book.getPrice(),
                book.getQuantity()
        );
    }
}
