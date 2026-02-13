package library.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Book {
  private final String isbn;
  private final String title;
  private final String author;
  private final List<String> tags;
  private final int totalCopies;
  private int availableCopies;

  public Book(String isbn, String title, String author, List<String> tags, int totalCopies) {
    if (totalCopies < 1) {
      throw new IllegalArgumentException("totalCopies must be at least 1");
    }
    this.isbn = isbn;
    this.title = title;
    this.author = author;
    this.tags = new ArrayList<>(tags);
    this.totalCopies = totalCopies;
    this.availableCopies = totalCopies;
  }

  public String getIsbn() {
    return isbn;
  }

  public String getTitle() {
    return title;
  }

  public String getAuthor() {
    return author;
  }

  public List<String> getTags() {
    return Collections.unmodifiableList(tags);
  }

  public int getTotalCopies() {
    return totalCopies;
  }

  public int getAvailableCopies() {
    return availableCopies;
  }

  public boolean borrowCopy() {
    if (availableCopies <= 0) {
      return false;
    }
    availableCopies--;
    return true;
  }

  public void returnCopy() {
    if (availableCopies < totalCopies) {
      availableCopies++;
    }
  }
}
