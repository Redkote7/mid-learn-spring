package ru.vagapov.spring.service;

import ru.vagapov.spring.dto.Book;
import ru.vagapov.spring.dto.User;

import java.util.List;

/**
 * Интерфейс BookService (сервис) - отвечает за бизнес-логику для взаимодействия с книгами
 */
public interface BookService {

    /**
     * Метод возвращающий список всех книг
     * @return список книг
     */
    List<Book> findAll();

    /**
     * Метод добавляющий новую книгу
     * @param book
     */
    void createBook(Book book);

    /**
     * Метод обновляющий данные книги
     * @param book
     */
    void updateBook(Long id, Book book);

    /**
     * Метод удаляющий книгу по ID
     * @param id
     */
    void deleteBook(Long id);

    /**
     * Метод ищущий книгу по названию
     * @param bookTitle
     * @return Book
     */
    Book findBookByTitle(String bookTitle);

    /**
     * Метод ищущий книгу по ID
     * @param id
     * @return
     */
    Book findBookById(Long id);

    /**
     * Метод, чтобы взять книгу в аренду по ID
     * @param id
     */
    void rentBook(Long id);

    /**
     * Метод, который возвращает книгу с аренды по ID
     * @param id
     */
    void returnBook(Long id);

    List<Book> findByOwnerUserName (String username);
}
