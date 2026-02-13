import java.time.LocalDate;
import java.util.List;
import library.core.DefaultFinePolicy;
import library.core.LibraryCatalog;
import library.model.Book;
import library.model.Member;
import library.service.LibraryService;

public class Main {
  public static void main(String[] args) {
    LibraryCatalog catalog = new LibraryCatalog();

    catalog.addBook(new Book("978-0134685991", "Effective Java", "Joshua Bloch", List.of("java", "oop"), 2));
    catalog.addBook(new Book("978-0132350884", "Clean Code", "Robert C. Martin", List.of("software", "design"), 1));

    LibraryService service = new LibraryService(catalog, new DefaultFinePolicy(2.5));
    Member member = new Member("M-1001", "Goktug Karaca", "karacagoktug73@gmail.com");

    boolean borrowed = service.borrowBook(member, "978-0134685991", LocalDate.now().minusDays(10), 7);
    System.out.println("Borrow result: " + borrowed);

    double fine = service.returnBook(member, "978-0134685991", LocalDate.now());
    System.out.println("Fine due: " + fine);

    System.out.println("Search results for 'java':");
    for (Book book : catalog.search("java")) {
      System.out.println("- " + book.getTitle() + " by " + book.getAuthor());
    }
  }
}
