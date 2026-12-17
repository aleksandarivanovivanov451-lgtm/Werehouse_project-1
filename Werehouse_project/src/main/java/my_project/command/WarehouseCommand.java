package my_project.command;

import my_project.Exception.WarehouseException;

import java.io.IOException;

public interface WarehouseCommand<T> {
    T execute() throws WarehouseException, IOException;
}
