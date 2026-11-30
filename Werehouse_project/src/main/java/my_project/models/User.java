package my_project.models;

import my_project.enums.Role;

//Складови оператори и администратори
public class User {
    private String username; // Потребителско име
    private String password; // парола
    private String fullName; // Цяло име
    private Role role; //роля

    public User(String username, String password, String fullName, Role role) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Потребителското име не може да бъде празно.");
        }
        this.username = username.trim();
        this.password = password;
        this.fullName = fullName;
        this.role = role;
    }
    // ПРоверка на паролата
    public boolean checkPassword(String inputPassword) {
        return this.password != null && this.password.equals(inputPassword);
    }

    public String getUsername() { return username; }
    public String getFullName() { return fullName; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    @Override
    public String toString() {
        return fullName + " (" + role + ")";
    }
}
