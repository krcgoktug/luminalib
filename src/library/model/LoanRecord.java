package library.model;

import java.time.LocalDate;

public class LoanRecord {
  private final String memberId;
  private final String isbn;
  private final LocalDate borrowedOn;
  private final LocalDate dueOn;

  public LoanRecord(String memberId, String isbn, LocalDate borrowedOn, LocalDate dueOn) {
    this.memberId = memberId;
    this.isbn = isbn;
    this.borrowedOn = borrowedOn;
    this.dueOn = dueOn;
  }

  public String getMemberId() {
    return memberId;
  }

  public String getIsbn() {
    return isbn;
  }

  public LocalDate getBorrowedOn() {
    return borrowedOn;
  }

  public LocalDate getDueOn() {
    return dueOn;
  }
}
