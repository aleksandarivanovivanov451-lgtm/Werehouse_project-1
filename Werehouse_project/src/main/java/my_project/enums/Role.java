package my_project.enums;

//Дефинира ролите и правата за достъп в системата

public enum Role {
    ADMIN("Администратор"),
    OPERATOR("Складов оператор"),
    MANAGER("Мениджър / Счетоводител");

    private final String displayName;

    Role(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}