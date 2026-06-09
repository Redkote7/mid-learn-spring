package ru.vagapov.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.vagapov.spring.dto.User;
import ru.vagapov.spring.entity.BookEntity;
import ru.vagapov.spring.service.BookService;
import ru.vagapov.spring.service.UserService;

import java.util.List;

@Controller
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/library")
    public String bookLibrary(Model model) {
        List<BookEntity> books = bookService.findAll();
        model.addAttribute("books", books);
        return "library";
    }

    @RequestMapping("/library/new")
    public String newBookForm(Model model) {
        BookEntity book= new BookEntity();
        model.addAttribute("book", book);
        return "createBook";
    }

    @RequestMapping(value = "/library/save", method = RequestMethod.POST)
    public String saveUser(@ModelAttribute("book") BookEntity book) {
        bookService.createBook(book);
        return "redirect:/library";
    }

    @RequestMapping("/library/delete/{id}")
    public String delete(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "redirect:/library";
    }

    @RequestMapping("/library/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        BookEntity book = bookService.findBookById(id);
        model.addAttribute("book", book);
        return "updateBook";
    }

    @PostMapping("/library/editSave/{id}")
    public String editBook(@PathVariable Long id, @ModelAttribute BookEntity book) {
        bookService.updateBook(book);
        return "redirect:/library";
    }

}
