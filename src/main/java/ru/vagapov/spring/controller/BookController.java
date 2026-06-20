package ru.vagapov.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.vagapov.spring.dto.Book;
import ru.vagapov.spring.service.BookService;

import java.security.Principal;
import java.util.List;

@Controller
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/library")
    public String bookLibrary(Model model) {
        List<Book> books = bookService.findAll();
        model.addAttribute("books", books);
        return "library";
    }

    @GetMapping("/admin/library")
    public String adminLibrary(Model model) {
        List<Book> books = bookService.findAll();
        model.addAttribute("books", books);
        return "admin-lib";
    }

    @GetMapping("/admin/library/new")
    public String newBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "createBook";
    }

    @PostMapping("/admin/library/save")
    public String saveBook(@ModelAttribute Book book) {
        bookService.createBook(book);
        return "redirect:/admin/library";
    }

    @GetMapping("/admin/library/delete/{id}")
    public String delete(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "redirect:/admin/library";
    }

    @GetMapping("/admin/library/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("book", bookService.findBookById(id));
        return "updateBook";
    }

    @PostMapping("/admin/library/editSave/{id}")
    public String editBook(@PathVariable Long id, @ModelAttribute Book book) {
        bookService.updateBook(id, book);
        return "redirect:/admin/library";
    }

    @PostMapping("/library/rent/{id}")
    public String rentBook(@PathVariable Long id) {
        bookService.rentBook(id);
        return "redirect:/library";
    }

    @PostMapping("/library/return/{id}")
    public String returnBook(@PathVariable Long id) {
        bookService.returnBook(id);
        return "redirect:/user";
    }

}