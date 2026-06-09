package ru.vagapov.spring.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.vagapov.spring.entity.BookEntity;

public interface BookDao extends JpaRepository<BookEntity, Long> {

    /**
     * Поиск книги по названию
     * @param BookTitle
     * @return BookEntity
     */
    BookEntity findByBookTitle(String BookTitle);

}
