package main.java.com.bibliotheque.model;

public class Book {
    private String id;
    private String title;
    private String author;
    private String isbn;
    private boolean available;

    public Book(String id, String title, String author, String isbn) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.available = true;
    }

    // Getters et setters...

    @Override
    public String toString() {
        return "Book [id=" + id + ", title=" + title + ", author=" + author +
               ", isbn=" + isbn + ", available=" + available + "]";
    }
}