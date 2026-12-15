package my_project.service;

import my_project.Exception.UnauthorizedAccessException;
import my_project.Exception.WarehouseException;
import my_project.enums.Role;
import my_project.enums.Unit;
import my_project.models.*;
import my_project.observer.StockAlertListener;
import my_project.persistence.FileHandler;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class WarehouseService {
    private Warehouse warehouse;
    private final String dataFilepath;
    private User currentUser;
    private final List<StockAlertListener> globalListener = new ArrayList<>();

    public WarehouseService(String dataFilepath) throws IOException {
        this.warehouse = FileHandler.load(dataFilepath);
        this.dataFilepath = dataFilepath;
    }
    // Закачане на JavaFX слушател за критичен минимум към касата и всички стоки
    public void registerAlertListener(StockAlertListener listener){
        globalListener.add(listener);
        warehouse.getCashRegister().addListener(listener);
        for (Product p : warehouse.getProducts()){
            p.addListener(listener);
        }
    }

    public void saveChange() throws IOException{
        FileHandler.save(dataFilepath, warehouse);
    }

    // ==================== АВТЕНТИКАЦИЯ И ПРАВА ====================

    public User login(String username, String password) throws UnauthorizedAccessException {
        for (User u : warehouse.getUsers()){
            if (u.getUsername().equalsIgnoreCase(username.trim()) && u.checkPassword(password)){
                this.currentUser = u;
                return u;
            }
        }
        throw new UnauthorizedAccessException("Грешно потребителско име или парола!");
    }

    public void logout(){
        this.currentUser = null;
    }

    public User getCurrentUser(){
        return  currentUser;
    }

    public Warehouse getWarehouse(){
        return warehouse;
    }

    public void requireRole(Role... allowedRoles) throws UnauthorizedAccessException{
        if (currentUser == null){
            throw new UnauthorizedAccessException("НЯма влязъл потребител в системаат!");
        }
        for (Role r: allowedRoles){
            if (currentUser.getRole() == r) return;
        }
        throw new UnauthorizedAccessException("НЯМа права ( " + currentUser.getRole() + ") за тази операция ");
    }

    // ==================== УПРАВЛЕНИЕ НА УЧАСТНИЦИ И НОМЕНКЛАТУРИ ====================
//СЪздаване ан потрбител
    public void createUser (String username, String password , String fullName , Role role) throws WarehouseException, IOException {
        requireRole(Role.ADMIN);
        boolean exits = warehouse.getUsers().stream().anyMatch(u->u.getUsername().equalsIgnoreCase(username.trim()));
        if (exits){
            throw new WarehouseException("ПОтребителя с име " + username + " вече съществува!");
        }
        warehouse.getUsers().add(new User(username, password, fullName, role));
        saveChange();
    }
//Създаване на партньор
    public void createPartner(boolean isSupplier, String name, String bulstat, String address) throws WarehouseException, IOException{
        requireRole(Role.ADMIN, Role.OPERATOR);
        String id =(isSupplier ? "SUP-" : "CLI-") + (warehouse.getPartners().size() + 1);
        Partner partner = isSupplier ? new Supplier(id,name, bulstat, address)
                : new Client(id, name , bulstat, address);
        warehouse.getPartners().add(partner);
        saveChange();
    }
//Създаване на продъкт
    public void createProduct(String name, Unit unit, double purchasePrice , double sellingPrice, double creiticalMin)
        throws WarehouseException, IOException {
        requireRole(Role.ADMIN, Role.OPERATOR);
        if (purchasePrice<0 || sellingPrice < 0 || creiticalMin < 0){
            throw new WarehouseException("Цените и критичния минимум не могат да бъдат отрицателни");
        }
        String id = "PRD-" + (warehouse.getProducts().size()+1);
        Product product = new Product(id, name, unit, purchasePrice, sellingPrice, 0.0, creiticalMin);
        for (StockAlertListener l : globalListener){
            product.addListener(l);
        }
        warehouse.getProducts().add(product);
        saveChange();
    }



}
