package my_project.command;

import my_project.Exception.UnauthorizedAccessException;
import my_project.Exception.WarehouseException;
import my_project.models.User;
import my_project.models.Warehouse;

import java.io.IOException;

public class LoginCommand implements WarehouseCommand<User>{
    private final Warehouse warehouse;
    private final String username;
    private final String password;

    public LoginCommand(Warehouse warehouse, String username, String password) {
        this.warehouse = warehouse;
        this.username = username;
        this.password = password;
    }

    @Override
    public User execute() throws WarehouseException, IOException {
        for (User u: warehouse.getUsers()){
            if (u.getUsername().equalsIgnoreCase(username) && u.checkPassword(password)){
                return u;
            }
        };
        throw  new UnauthorizedAccessException("Грешно потребителско име или парола!");
    }
}
