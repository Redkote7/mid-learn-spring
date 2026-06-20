package ru.vagapov.spring.mappers;

import ru.vagapov.spring.dto.Book;
import ru.vagapov.spring.entity.BookEntity;

public class BookMapper {
    public static Book toBookDto (BookEntity bookEntity) {
       Book book = new Book();
        book.setOwner(bookEntity.getOwner());
        book.setBookTitle(bookEntity.getBookTitle());
        book.setAuthor(bookEntity.getAuthor());
        book.setNumberOfPages(bookEntity.getNumberOfPages());
        book.setId(bookEntity.getId());
        book.setStartOfRent(bookEntity.getStartOfRent());
        book.setEndOfRent(bookEntity.getEndOfRent());
        book.setInRental(bookEntity.getInRental());
        book.setRentPrice(bookEntity.getRentPrice());
        book.setRentCount(bookEntity.getRentCount());
        return book;
    }

    public static BookEntity toBookEntity (Book book) {
        BookEntity bookEntity = new BookEntity();
        bookEntity.setOwner(book.getOwner());
        bookEntity.setBookTitle(book.getBookTitle());
        bookEntity.setAuthor(book.getAuthor());
        bookEntity.setNumberOfPages(book.getNumberOfPages());
        bookEntity.setId(book.getId());
        bookEntity.setStartOfRent(book.getStartOfRent());
        bookEntity.setEndOfRent(book.getEndOfRent());
        bookEntity.setInRental(book.getInRental());
        bookEntity.setRentPrice(book.getRentPrice());
        bookEntity.setRentCount(book.getRentCount());
        return bookEntity;
    }
}
