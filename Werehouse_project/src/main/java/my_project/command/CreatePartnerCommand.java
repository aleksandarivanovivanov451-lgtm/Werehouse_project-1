package my_project.command;

import my_project.Exception.UnauthorizedAccessException;
import my_project.Exception.WarehouseException;
import my_project.enums.Role;
import my_project.models.*;
import my_project.persistence.FileHandler;

import java.io.IOException;

public class CreatePartnerCommand implements WarehouseCommand<Partner> {
    private final Warehouse warehouse;
    private final User currentUser;

    private final boolean isSupplier;
    private final String name;
    private final String bulstat;
    private final String address;

    public CreatePartnerCommand(Warehouse warehouse, User currentUser,
                                boolean isSupplier, String name, String bulstat, String address) {
        this.warehouse = warehouse;
        this.currentUser = currentUser;
        this.isSupplier = isSupplier;
        this.name = name;
        this.bulstat = bulstat;
        this.address = address;
    }

    @Override
    public Partner execute() throws WarehouseException, IOException {
        if (currentUser == null || (currentUser.getRole() != Role.ADMIN && currentUser.getRole() != Role.OPERATOR)) {
            throw new UnauthorizedAccessException("Нямате права да регистрирате контрагенти!");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new WarehouseException("Името на фирмата е задължително!");
        }

        String id = (isSupplier ? "SUP-" : "CLI-") + (warehouse.getPartners().size() + 1);
        Partner partner = isSupplier
                ? new Supplier(id, name.trim(), bulstat.trim(), address.trim())
                : new Client(id, name.trim(), bulstat.trim(), address.trim());

        warehouse.getPartners().add(partner);
        FileHandler.save(warehouse);
        return partner;
    }
}
