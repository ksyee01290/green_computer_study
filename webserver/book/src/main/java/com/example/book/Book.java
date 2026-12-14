package com.example.book;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Date;

import jakarta.servlet.http.HttpServletRequest;

public class Book {
    private int bookid;
    private String title;
    private String author;
    private String publisher;
    private int price;
    private String description;
    private String origin_filename;
    private String saved_filename;
    private boolean notice;
    private LocalDateTime createdAt;

    public Book() {}

    public static Book form(HttpServletRequest request){
        Book f = new Book();
        String bookids = request.getParameter("bookid");
        if(bookids != null && !bookids.trim().isEmpty()){
            f.bookid = Integer.parseInt(bookids.trim());
        }
        f.title = trim(request.getParameter("title"));
        f.author = trim(request.getParameter("author"));
        f.publisher = trim(request.getParameter("publisher"));
        String prices = request.getParameter("price");
        if(prices != null && !prices.trim().isEmpty()){
            f.price = Integer.parseInt(prices.trim());
        }
        f.description = trim(request.getParameter("description"));

        return f;
    }

    public Book(int bookid, String title, String author, String publisher, int price, String description, String origin_filename, String saved_filename, boolean notice, LocalDateTime createdAt) {
        this.bookid = bookid;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.price = price;
        this.description = description;
        this.origin_filename = origin_filename;
        this.saved_filename = saved_filename;
        this.notice = notice;
        this.createdAt = createdAt;
    }

    private static String trim(String s){
        return s == null ? "" : s.trim();
    }


    //getter
    public String getAuthor() {
        return author;
    }

    public int getBookid() {
        return bookid;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getDescription() {
        return description;
    }

    public String getOrigin_filename() {
        return origin_filename;
    }

    public int getPrice() {
        return price;
    }

    public String getPublisher() {
        return publisher;
    }

    public String getSaved_filename() {
        return saved_filename;
    }

    public String getTitle() {
        return title;
    }

    public boolean isNotice() {
        return notice;
    }

    // setter
    public void setAuthor(String author) {
        this.author = author;
    }

    public void setBookid(int bookid) {
        this.bookid = bookid;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setNotice(boolean notice) {
        this.notice = notice;
    }

    public void setOrigin_filename(String origin_filename) {
        this.origin_filename = origin_filename;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setSaved_filename(String saved_filename) {
        this.saved_filename = saved_filename;
    }

    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public Date getCreatedDate(){
        return createdAt == null ? null : Timestamp.valueOf(createdAt);
    }
}
