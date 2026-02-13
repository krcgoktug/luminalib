package library.model;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Member extends User {
  private final Set<String> borrowedIsbns = new HashSet<>();

  public Member(String id, String fullName, String email) {
    super(id, fullName, email);
  }

  @Override
  public Role getRole() {
    return Role.MEMBER;
  }

  public Set<String> getBorrowedIsbns() {
    return Collections.unmodifiableSet(borrowedIsbns);
  }

  public void markBorrowed(String isbn) {
    borrowedIsbns.add(isbn);
  }

  public void markReturned(String isbn) {
    borrowedIsbns.remove(isbn);
  }
}
