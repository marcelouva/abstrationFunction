import java.util.ArrayList;
import java.util.List;

public class Library implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private String web_page;
    private String address;
    private String telephone;
    private List<Book> books;

    public Library(String name, String web_page, String address, String telephone) {
        this.name = name;
        this.web_page = web_page;
        this.address = address;
        this.telephone = telephone;
        this.books = new ArrayList<>();
    }

    public Library(String name, String web_page, String address, String telephone, List<Book> books) {
        this.name = name;
        this.web_page = web_page;
        this.address = address;
        this.telephone = telephone;
        this.books = books;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getWeb_page() {
        return this.web_page;
    }

    public void setWeb_page(String web_page) {
        this.web_page = web_page;
    }

    public String getAddress() {
        return this.address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getTelephone() {
        return this.telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public List<Book> getBooks() {
        return this.books;
    }

    public void addBook(Book book) {
        this.books.add(book);
    }

    public String cheapest_book_by(Author author) {
        if (this.books.isEmpty()) {
            throw new IllegalStateException("Library must have books");
        }
        Book cheapest = null;
        float price = Float.POSITIVE_INFINITY;
        for (Book book : this.books) {
            if (book.getAuthors().contains(author) && book.getPrice() <= price) {
                cheapest = book;
                price = book.getPrice();
            }
        }
        if (cheapest == null) {
            return null;
        }
        return cheapest.getTitle();
    }

    public int book_count() {
        return this.books.size();
    }

    public boolean has_books() {
        return !this.books.isEmpty();
    }
}
