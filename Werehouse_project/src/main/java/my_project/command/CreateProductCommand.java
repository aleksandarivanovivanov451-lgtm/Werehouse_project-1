package my_project.command;

import my_project.Exception.UnauthorizedAccessException;
import my_project.Exception.WarehouseException;
import my_project.enums.Role;
import my_project.enums.Unit;
import my_project.models.Product;
import my_project.models.User;
import my_project.models.Warehouse;
import my_project.observer.StockAlertListener;
import my_project.persistence.FileHandler;

import java.io.IOException;
import java.util.List;

public class CreateProductCommand implements WarehouseCommand<Product> {
    private final Warehouse warehouse;
    private final User currentUser;
    private final List<StockAlertListener> listeners;

    private final String name;
    private final Unit unit;
    private final double purchasePrice;
    private final double sellingPrice;
    private final double criticalMin;

    public CreateProductCommand(Warehouse warehouse, User currentUser,
                                List<StockAlertListener> listeners,
                                String name, Unit unit, double purchasePrice,
                                double sellingPrice, double criticalMin) {
        this.warehouse = warehouse;
        this.currentUser = currentUser;
        this.listeners = listeners;
        this.name = name;
        this.unit = unit;
        this.purchasePrice = purchasePrice;
        this.sellingPrice = sellingPrice;
        this.criticalMin = criticalMin;
    }

    @Override
    public Product execute() throws WarehouseException, IOException {
        if (currentUser == null || (currentUser.getRole() != Role.ADMIN && currentUser.getRole() != Role.OPERATOR)) {
            throw new UnauthorizedAccessException("Нямате права да създавате номенклатури!");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new WarehouseException("Името на стоката не може да бъде празно!");
        }
        if (purchasePrice < 0 || sellingPrice < 0 || criticalMin < 0) {
            throw new WarehouseException("Цените и критичният минимум не могат да бъдат отрицателни!");
        }

        String id = "PRD-" + (warehouse.getProducts().size() + 1);
        Product product = new Product(id, name.trim(), unit, purchasePrice, sellingPrice, 0.0, criticalMin);
        for (StockAlertListener l : listeners) {
            product.addListener(l);
        }

        warehouse.getProducts().add(product);
        FileHandler.save(warehouse);
        return product;
    }
}