package com.example.book;

public interface AdminManageable {
    void bookcreate(Book book);
    void bookdelete(Book book);
    void bookselect(Book book);
    void dbclose();
}
