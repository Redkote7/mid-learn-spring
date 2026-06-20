package ru.vagapov.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.vagapov.spring.dto.Book;
import ru.vagapov.spring.dto.User;
import ru.vagapov.spring.service.BookService;
import ru.vagapov.spring.service.UserService;

import java.security.Principal;
import java.util.List;

@Controller
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private BookService bookService;

    @GetMapping("/")
    public String home(Model model) {
        List<User> users = userService.findAll();
        model.addAttribute("users", users);
        return "index";
    }

    @RequestMapping("/admin/new")
    public String newUserForm(Model model) {
        User user = new User();
        model.addAttribute("user", user);
        return "createUser";
    }

    @RequestMapping(value = "/admin/save", method = RequestMethod.POST)
    public String saveUser(@ModelAttribute("user") User user) {
        userService.createUser(user);
        return "redirect:/admin";
    }

    @RequestMapping("/admin/delete/{id}")
    public String delete(@PathVariable Long id) {
        userService.deleteUser(id);
        return "redirect:/admin";
    }

    @RequestMapping("/admin/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        User user = userService.findById(id);
        model.addAttribute("user", user);
        return "updateUser";
    }

    @PostMapping("/admin/editSave/{id}")
    public String editUser(@PathVariable Long id, @ModelAttribute User user) {
        userService.updateUser(user, id);
    return "redirect:/admin";
    }

    @GetMapping("/user")
    public String userPage(Principal principal, Model model) {
        String username = principal.getName();

        User user = userService.findUserByUserName(username);
        model.addAttribute("user", user);

        List<Book> bookList = bookService.findByOwnerUserName(username);
        model.addAttribute("books", bookList);

        return "user";
    }

    @GetMapping("/admin")
    public String adminPage(Model model) {
            List<User> users = userService.findAll();
            model.addAttribute("users", users);
        return "admin";
    }
}