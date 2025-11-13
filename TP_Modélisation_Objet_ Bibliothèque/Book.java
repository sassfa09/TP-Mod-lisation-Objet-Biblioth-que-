import java.util.Objects;

public class Book {
    private final Isbn isbn;
    private final String title, author;
    private final int year;

    public Book(Isbn isbn, String title, String author, int year) {
        if (isbn == null || title == null || author == null)
            throw new IllegalArgumentException("Champs obligatoires");
        this.isbn = isbn; this.title = title; this.author = author; this.year = year;
    }

    public Isbn getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }

    @Override
    public String toString() {
        return "Book{isbn=" + isbn + ", title='" + title + "', author='" + author + "', year=" + year + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book b)) return false;
        return isbn.equals(b.isbn);
    }
    @Override
    public int hashCode() { return Objects.hash(isbn); }
}
