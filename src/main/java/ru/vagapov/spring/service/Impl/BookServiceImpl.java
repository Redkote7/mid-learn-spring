package ru.vagapov.spring.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.vagapov.spring.dao.BookDao;
import ru.vagapov.spring.dto.Book;
import ru.vagapov.spring.dto.User;
import ru.vagapov.spring.entity.BookEntity;
import ru.vagapov.spring.entity.UserEntity;
import ru.vagapov.spring.mappers.BookMapper;
import ru.vagapov.spring.service.BookService;
import ru.vagapov.spring.service.UserService;

import javax.persistence.EntityNotFoundException;
import java.security.Principal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static ru.vagapov.spring.mappers.BookMapper.toBookEntity;
import static ru.vagapov.spring.mappers.BookMapper.toBookDto;
import static ru.vagapov.spring.mappers.UserMapper.toEntity;

@Service
public class BookServiceImpl implements BookService {

    private final BookDao bookDao;
    private final UserService userService;

    @Autowired
    public BookServiceImpl(BookDao bookDao, UserService userService) {
        this.bookDao = bookDao;
        this.userService = userService;
    }

    @Override
    public List<Book> findAll() {
        List<BookEntity> bookEntityList = bookDao.findAll();
        List<Book> bookList = new ArrayList<>();
        for (BookEntity bookEntity : bookEntityList) {
            bookList.add(toBookDto(bookEntity));
        }
        return bookList;
    }

    @Override
    public void createBook(Book book) {
        bookDao.save(toBookEntity(book));
    }

    @Override
    public void updateBook(Long id, Book book) {
        BookEntity bookEntity= bookDao.findById(id).orElseThrow();

        bookEntity.setBookTitle(book.getBookTitle());
        bookEntity.setAuthor(book.getAuthor());
        bookEntity.setNumberOfPages(book.getNumberOfPages());
        bookEntity.setRentPrice(book.getRentPrice());
        bookEntity.setInRental(book.getInRental());
        bookEntity.setStartOfRent(book.getStartOfRent());
        bookEntity.setEndOfRent(book.getEndOfRent());
        bookEntity.setRentCount(book.getRentCount());
        bookEntity.setOwner(book.getOwner());

        bookDao.save(toBookEntity(toBookDto(bookEntity)));
    }

    @Override
    public void deleteBook(Long id) {
        BookEntity bookEntity = bookDao.findById(id).orElseThrow();
        bookDao.delete(bookEntity);
    }

    @Override
    public Book findBookByTitle(String bookTitle) {
        return toBookDto(bookDao.findByBookTitle(bookTitle));
    }

    @Override
    public Book findBookById(Long id) {
        return toBookDto(bookDao.findById(id).orElseThrow(() -> new EntityNotFoundException("Книга с ID " + id + " не найдена")));
    }

    @Override
    @Transactional
    public void rentBook(Long id) {
        Book book = findBookById(id);

        if (book.getInRental()) throw new IllegalStateException("Книга уже в аренде");

        Authentication userAuth = SecurityContextHolder.getContext().getAuthentication();
        String username = userAuth.getName();
        UserEntity user = userService.findUserEntityByUserName(username);

        book.setOwner(user);
        book.setStartOfRent(LocalDate.now());
        book.setEndOfRent(LocalDate.now().plusMonths(1));
        book.setInRental(true);
        book.setRentCount(book.getRentCount() + 1);

        updateBook(id, book);
    }

    @Override
    @Transactional
    public void returnBook(Long id) {
        Book book = findBookById(id);

        if (!book.getInRental()) throw new IllegalStateException("Книга не была в аренде");

        Authentication userAuth = SecurityContextHolder.getContext().getAuthentication();
        String username = userAuth.getName();
        UserEntity user = userService.findUserEntityByUserName(username);

        if (user.getId().equals(book.getOwner().getId())) {
            book.setInRental(false);
            book.setOwner(null);
            book.setStartOfRent(null);
            book.setEndOfRent(null);
            updateBook(id, book);

        } else throw new IllegalStateException("Нет доступа");
    }

    @Override
    public List<Book> findByOwnerUserName(String username) {
        return bookDao.findByOwnerUserName(username).stream().map(BookMapper::toBookDto).toList();
    }
}
