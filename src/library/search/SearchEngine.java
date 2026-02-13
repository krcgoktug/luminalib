package library.search;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import library.model.Book;

public class SearchEngine {
  private final Map<String, Set<String>> tokenToIsbn = new HashMap<>();
  private final Map<String, Book> books = new HashMap<>();

  public void indexBook(Book book) {
    books.put(book.getIsbn(), book);
    indexText(book.getIsbn(), book.getTitle());
    indexText(book.getIsbn(), book.getAuthor());
    for (String tag : book.getTags()) {
      indexText(book.getIsbn(), tag);
    }
  }

  public void removeBook(String isbn) {
    books.remove(isbn);
    tokenToIsbn.values().forEach(set -> set.remove(isbn));
  }

  public List<Book> search(String query) {
    if (query == null || query.isBlank()) {
      return new ArrayList<>(books.values());
    }

    String[] tokens = normalize(query).split("\\s+");
    Set<String> result = new HashSet<>();

    for (String token : tokens) {
      if (token.isBlank()) {
        continue;
      }
      Set<String> hits = tokenToIsbn.get(token);
      if (hits != null) {
        result.addAll(hits);
      }
    }

    List<Book> output = new ArrayList<>();
    for (String isbn : result) {
      Book book = books.get(isbn);
      if (book != null) {
        output.add(book);
      }
    }
    return output;
  }

  private void indexText(String isbn, String text) {
    for (String token : normalize(text).split("\\s+")) {
      if (!token.isBlank()) {
        tokenToIsbn.computeIfAbsent(token, key -> new HashSet<>()).add(isbn);
      }
    }
  }

  private String normalize(String text) {
    return text.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9 ]", " ").trim();
  }
}
