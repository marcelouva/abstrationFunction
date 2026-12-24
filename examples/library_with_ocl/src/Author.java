import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Author implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private LocalDate birth;
    private List<Book> books;

    public Author(String name, LocalDate birth) {
        this.name = name;
        this.birth = birth;
        this.books = new ArrayList<>();
    }

    public Author(String name, LocalDate birth, List<Book> books) {
        this.name = name;
        this.birth = birth;
        this.books = books;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirth() {
        return this.birth;
    }

    public void setBirth(LocalDate birth) {
        this.birth = birth;
    }

    public List<Book> getBooks() {
        return this.books;
    }

    public void addBook(Book book) {
        this.books.add(book);
    }

    public int book_count() {
        return this.books.size();
    }

    public boolean has_books() {
        return !this.books.isEmpty();
    }
}
