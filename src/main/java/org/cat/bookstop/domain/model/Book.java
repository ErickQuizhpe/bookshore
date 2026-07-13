package org.cat.bookstop.domain.model;

public class Book {
    private String  title;
    private Author author;
    private Integer publicationYear;

    public Book(String title, Author author, Integer publicationYear) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
    }

    @Override
    public String toString(){
        return "Book{" +
                ", title='" + title + '\'' +
                ", publicationYear=" + publicationYear +
                ", author=" + author +
                '}';
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public Integer getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }
}
