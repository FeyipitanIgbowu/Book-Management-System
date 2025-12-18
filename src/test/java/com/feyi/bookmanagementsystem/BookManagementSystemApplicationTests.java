package com.feyi.bookmanagementsystem;

import com.feyi.bookmanagementsystem.model.Book;
import com.feyi.bookmanagementsystem.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class BookManagementSystemApplicationTests {

    @Autowired
    private BookService bookService;

    @Test
    void testThatYouCanSaveABook() {
        Book book = new Book();
        book.setId(UUID.randomUUID().toString());
        book.setTitle("Test Book");
        book.setAuthor("Feyi");
        book.setIsbn("1234567890");
        book.setPrice(15.0);
        book.setPublishedDate("2025-12-18");

        Book savedBook = bookService.saveBook(book);
        assertThat(savedBook).isNotNull();
        assertThat(savedBook.getId()).isEqualTo(book.getId());
    }

    @Test
    void testThatYouCanFindBookById() {
        Book book = new Book();
        book.setId(UUID.randomUUID().toString());
        book.setTitle("Another Book");
        book.setAuthor("Feyi");
        book.setIsbn("0987654321");
        book.setPrice(20.0);
        book.setPublishedDate("2025-12-18");

        bookService.saveBook(book);

        Book foundBook = bookService.getBookById(book.getId());
        assertThat(foundBook).isNotNull();
        assertThat(foundBook.getTitle()).isEqualTo(book.getTitle());
    }
}
