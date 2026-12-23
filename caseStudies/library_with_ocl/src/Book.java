import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Book implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private String title;
    private int pages;
    private int stock;
    private float price;
    private LocalDate release;
    private Genre genre;
    private List<Library> library;
    private List<Author> authors;

    public Book(String title, int pages, int stock, float price, LocalDate release, Genre genre) {
        this.title = title;
        this.pages = pages;
        this.stock = stock;
        this.price = price;
        this.release = release;
        this.genre = genre;
        this.library = new ArrayList<>();
        this.authors = new ArrayList<>();
    }

    public Book(String title, int pages, int stock, float price, LocalDate release, Genre genre, List<Library> library, List<Author> authors) {
        this.title = title;
        this.pages = pages;
        this.stock = stock;
        this.price = price;
        this.release = release;
        this.genre = genre;
        this.library = library;
        this.authors = authors;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPages() {
        return this.pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public int getStock() {
        return this.stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public float getPrice() {
        return this.price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public LocalDate getRelease() {
        return this.release;
    }

    public void setRelease(LocalDate release) {
        this.release = release;
    }

    public Genre getGenre() {
        return this.genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public List<Library> getLibrary() {
        return this.library;
    }

    public void addLibrary(Library library) {
        this.library.add(library);
    }

    public List<Author> getAuthors() {
        return this.authors;
    }

    public void addAuthor(Author author) {
        this.authors.add(author);
    }

    public void decrease_stock(int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("qty must be > 0");
        }
        if (this.stock < qty) {
            throw new IllegalArgumentException("stock must be >= qty");
        }
        this.stock = this.stock - qty;
    }

    public boolean is_available() {
        return this.stock > 0;
    }

    public void increase_stock(int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("qty must be > 0");
        }
        this.stock = this.stock + qty;
    }
}
