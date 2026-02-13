package library.core;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import library.model.Book;
import library.search.SearchEngine;

public class LibraryCatalog {
  private final Map<String, Book> byIsbn = new HashMap<>();
  private final ReadWriteLock lock = new ReentrantReadWriteLock();
  private final SearchEngine searchEngine = new SearchEngine();

  public void addBook(Book book) {
    lock.writeLock().lock();
    try {
      byIsbn.put(book.getIsbn(), book);
      searchEngine.indexBook(book);
    } finally {
      lock.writeLock().unlock();
    }
  }

  public void removeBook(String isbn) {
    lock.writeLock().lock();
    try {
      byIsbn.remove(isbn);
      searchEngine.removeBook(isbn);
    } finally {
      lock.writeLock().unlock();
    }
  }

  public Optional<Book> getByIsbn(String isbn) {
    lock.readLock().lock();
    try {
      return Optional.ofNullable(byIsbn.get(isbn));
    } finally {
      lock.readLock().unlock();
    }
  }

  public List<Book> search(String query) {
    lock.readLock().lock();
    try {
      return searchEngine.search(query);
    } finally {
      lock.readLock().unlock();
    }
  }

  public Collection<Book> listAll() {
    lock.readLock().lock();
    try {
      return new ArrayList<>(byIsbn.values());
    } finally {
      lock.readLock().unlock();
    }
  }
}
