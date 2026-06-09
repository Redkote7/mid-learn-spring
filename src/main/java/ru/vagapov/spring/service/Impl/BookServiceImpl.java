package ru.vagapov.spring.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.vagapov.spring.dao.BookDao;
import ru.vagapov.spring.entity.BookEntity;
import ru.vagapov.spring.entity.UserEntity;
import ru.vagapov.spring.service.BookService;
import ru.vagapov.spring.service.UserService;

import javax.persistence.EntityNotFoundException;
import java.time.LocalDate;
import java.util.List;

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
    public List<BookEntity> findAll() {
        return bookDao.findAll();
    }

    @Override
    public void createBook(BookEntity bookEntity) {
        bookDao.save(bookEntity);
    }

    @Override
    public void updateBook(BookEntity bookEntity) {
        bookDao.save(bookEntity);
    }

    @Override
    public void deleteBook(Long id) {
        BookEntity bookEntity = bookDao.findById(id).orElseThrow();
        bookDao.delete(bookEntity);
    }

    @Override
    public BookEntity findBookByTitle(String bookTitle) {
        return bookDao.findByBookTitle(bookTitle);
    }

    @Override
    public BookEntity findBookById(Long id) {
        return bookDao.findById(id).orElseThrow(() -> new EntityNotFoundException("Книга с ID " + id + " не найдена"));
    }

    @Override
    @Transactional
    public void rentBook(Long id) {
        BookEntity bookEntity = findBookById(id);

        if (bookEntity.getInRental()) throw new IllegalStateException("Книга уже в аренде");

        Authentication userAuth = SecurityContextHolder.getContext().getAuthentication();
        String username = userAuth.getName();
        UserEntity user = userService.findUserEntityByUserName(username);

        bookEntity.setOwner(user);
        bookEntity.setStartOfRent(LocalDate.now());
        bookEntity.setEndOfRent(LocalDate.now().plusMonths(1));
        bookEntity.setInRental(true);
        bookEntity.setRentCount(bookEntity.getRentCount() + 1);

        updateBook(bookEntity);
    }

    @Override
    @Transactional
    public void returnBook(Long id) {
        BookEntity bookEntity = findBookById(id);

        if (!bookEntity.getInRental()) throw new IllegalStateException("Книга не была в аренде");

        Authentication userAuth = SecurityContextHolder.getContext().getAuthentication();
        String username = userAuth.getName();
        UserEntity user = userService.findUserEntityByUserName(username);

        if (user.getId().equals(bookEntity.getOwner().getId())) {
            bookEntity.setInRental(false);
            bookEntity.setOwner(null);
            bookEntity.setStartOfRent(null);
            bookEntity.setEndOfRent(null);
            updateBook(bookEntity);
        } else throw new IllegalStateException("Нет доступа");
    }
}
