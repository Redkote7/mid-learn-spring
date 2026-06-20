package ru.vagapov.spring.dto;

import ru.vagapov.spring.entity.UserEntity;

import java.time.LocalDate;

public class Book {

    private Long id;

    private UserEntity owner;

    private String bookTitle;

    private String author;

    private int numberOfPages;

    private int rentPrice;

    private LocalDate startOfRent;

    private LocalDate endOfRent;

    private int rentCount;

    private boolean inRental;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setOwner(UserEntity owner) {
        this.owner = owner;
    }

    public UserEntity getOwner() {
        return owner;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    public int getRentPrice() {
        return rentPrice;
    }

    public void setRentPrice(int rentPrice) {
        this.rentPrice = rentPrice;
    }

    public LocalDate getStartOfRent() {
        return startOfRent;
    }

    public void setStartOfRent(LocalDate startOfRent) {
        this.startOfRent = startOfRent;
    }

    public LocalDate getEndOfRent() {
        return endOfRent;
    }

    public void setEndOfRent(LocalDate endOfRent) {
        this.endOfRent = endOfRent;
    }

    public int getRentCount() {
        return rentCount;
    }

    public void setRentCount(int rentCount) {
        this.rentCount = rentCount;
    }

    public boolean getInRental() {
        return inRental;
    }

    public void setInRental(boolean inRental) {
        this.inRental = inRental;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public Book() {}

    public Book(Long id, UserEntity owner, String bookTitle, String author, int numberOfPages, int rentPrice, LocalDate startOfRent, LocalDate endOfRent, int rentCount, boolean inRental) {
        this.id = id;
        this.owner = owner;
        this.bookTitle = bookTitle;
        this.author = author;
        this.numberOfPages = numberOfPages;
        this.rentPrice = rentPrice;
        this.startOfRent = startOfRent;
        this.endOfRent = endOfRent;
        this.rentCount = rentCount;
        this.inRental = inRental;
    }

}
