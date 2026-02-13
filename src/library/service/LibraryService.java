package library.service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import library.core.FinePolicy;
import library.core.LibraryCatalog;
import library.model.Book;
import library.model.LoanRecord;
import library.model.Member;

public class LibraryService {
  private final LibraryCatalog catalog;
  private final FinePolicy finePolicy;
  private final Map<String, LoanRecord> activeLoans = new HashMap<>();

  public LibraryService(LibraryCatalog catalog, FinePolicy finePolicy) {
    this.catalog = catalog;
    this.finePolicy = finePolicy;
  }

  public boolean borrowBook(Member member, String isbn, LocalDate borrowedOn, int loanDays) {
    Optional<Book> bookOpt = catalog.getByIsbn(isbn);
    if (bookOpt.isEmpty() || loanDays <= 0) {
      return false;
    }

    Book book = bookOpt.get();
    if (!book.borrowCopy()) {
      return false;
    }

    member.markBorrowed(isbn);
    LocalDate dueDate = borrowedOn.plusDays(loanDays);
    activeLoans.put(composeLoanKey(member.getId(), isbn), new LoanRecord(member.getId(), isbn, borrowedOn, dueDate));
    return true;
  }

  public double returnBook(Member member, String isbn, LocalDate returnedOn) {
    Optional<Book> bookOpt = catalog.getByIsbn(isbn);
    if (bookOpt.isEmpty()) {
      return 0.0;
    }

    LoanRecord record = activeLoans.remove(composeLoanKey(member.getId(), isbn));
    if (record == null) {
      return 0.0;
    }

    bookOpt.get().returnCopy();
    member.markReturned(isbn);
    return finePolicy.calculate(record.getDueOn(), returnedOn);
  }

  private String composeLoanKey(String memberId, String isbn) {
    return memberId + "::" + isbn;
  }
}
