package library.core;

import java.time.LocalDate;

public interface FinePolicy {
  double calculate(LocalDate dueDate, LocalDate returnedDate);
}
