package ru.vagapov.spring.service;

import ru.vagapov.spring.entity.BookEntity;

import java.util.List;

/**
 * Интерфейс BookService (сервис) - отвечает за бизнес-логику для взаимодействия с книгами
 */
public interface BookService {

    /**
     * Метод возвращающий список всех книг
     * @return список книг
     */
    List<BookEntity> findAll();

    /**
     * Метод добавляющий новую книгу
     * @param bookEntity
     */
    void createBook(BookEntity bookEntity);

    /**
     * Метод обновляющий данные книги
     * @param bookEntity
     */
    void updateBook(BookEntity bookEntity);

    /**
     * Метод удаляющий книгу по ID
     * @param id
     */
    void deleteBook(Long id);

    /**
     * Метод ищущий книгу по названию
     * @param bookTitle
     * @return
     */
    BookEntity findBookByTitle(String bookTitle);

    /**
     * Метод ищущий книгу по ID
     * @param id
     * @return
     */
    BookEntity findBookById(Long id);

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

}
