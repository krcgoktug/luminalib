package library.model;

public abstract class User {
  private final String id;
  private final String fullName;
  private final String email;

  protected User(String id, String fullName, String email) {
    this.id = id;
    this.fullName = fullName;
    this.email = email;
  }

  public String getId() {
    return id;
  }

  public String getFullName() {
    return fullName;
  }

  public String getEmail() {
    return email;
  }

  public abstract Role getRole();
}
