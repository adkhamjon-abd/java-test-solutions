import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private int nextId = 1;

    public Library() {
        this.books = new ArrayList<>();
    }

    public void addBook(String name, String author) {
        Book newBook = new Book(nextId++, name, author);
        books.add(newBook);
        System.out.println("Книга '" + name + "' добавлена с ID " + newBook.getId());
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null; // Возвращаем null, если книга не найдена
    }

    public boolean removeBook(int id) {
        return books.removeIf(book -> book.getId() == id);
    }
}