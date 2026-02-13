package library.model;

public class Admin extends User {
  public Admin(String id, String fullName, String email) {
    super(id, fullName, email);
  }

  @Override
  public Role getRole() {
    return Role.ADMIN;
  }
}
