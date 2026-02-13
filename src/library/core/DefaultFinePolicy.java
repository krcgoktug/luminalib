package library.core;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DefaultFinePolicy implements FinePolicy {
  private final double dailyLateFee;

  public DefaultFinePolicy(double dailyLateFee) {
    this.dailyLateFee = dailyLateFee;
  }

  @Override
  public double calculate(LocalDate dueDate, LocalDate returnedDate) {
    long overdueDays = ChronoUnit.DAYS.between(dueDate, returnedDate);
    if (overdueDays <= 0) {
      return 0.0;
    }
    return overdueDays * dailyLateFee;
  }
}
