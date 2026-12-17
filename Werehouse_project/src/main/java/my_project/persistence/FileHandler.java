package my_project.persistence;

import my_project.enums.OperationType;
import my_project.enums.Role;
import my_project.enums.Unit;
import my_project.models.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    // Пътят до файла е дефиниран веднъж тук
    public static final String DEFAULT_FILE = "warehouse_data.txt";

    // Удобни методи без подаване на filePath
    public static void save(Warehouse warehouse) throws IOException {
        save(DEFAULT_FILE, warehouse);
    }

    public static Warehouse load() throws IOException {
        return load(DEFAULT_FILE);
    }

    // Пълният запис във файл
    public static void save(String filePath, Warehouse warehouse) throws IOException {
        List<String> lines = new ArrayList<>();

        // 1. Запис на касата
        CashRegister cash = warehouse.getCashRegister();
        lines.add("CASH:" + cash.getBalance() + ";" + cash.getCriticalMinimum());

        // 2. Запис на потребителите
        for (User u : warehouse.getUsers()) {
            lines.add("USER:" + u.getUsername() + ";" + u.getFullName() + ";" + u.getRole().name());
        }

        // 3. Запис на доставчици и клиенти
        for (Partner p : warehouse.getPartners()) {
            String prefix = (p instanceof Supplier) ? "SUPPLIER:" : "CLIENT:";
            lines.add(prefix + p.getId() + ";" + p.getName() + ";" + p.getBulstat() + ";" + p.getAddress());
        }

        // 4. Запис на стоки (номенклатури)
        for (Product pr : warehouse.getProducts()) {
            lines.add("PRODUCT:" + pr.getId() + ";" + pr.getName() + ";" + pr.getUnit().name() + ";" +
                    pr.getPurchasePrice() + ";" + pr.getSellingPrice() + ";" +
                    pr.getQuantity() + ";" + pr.getCriticalMinimum());
        }

        // 5. Запис на фактури / операции
        for (Invoice inv : warehouse.getInvoices()) {
            lines.add("INVOICE:" + inv.getInvoiceNumber() + ";" + inv.getFormattedDate() + ";" +
                    inv.getType().name() + ";" + inv.getOperatorUsername() + ";" +
                    inv.getPartnerId() + ";" + inv.getPartnerName() + ";" +
                    inv.getProductId() + ";" + inv.getProductName() + ";" +
                    inv.getQuantity() + ";" + inv.getUnitPrice());
        }

        Files.write(Paths.get(filePath), lines);
    }

    // Пълното зареждане от файл
    public static Warehouse load(String filePath) throws IOException {
        Warehouse warehouse = new Warehouse("Централен Склад");
        Path path = Paths.get(filePath);

        if (!Files.exists(path)) {
            warehouse.getUsers().add(new User("admin", "admin", "Главен Администратор", Role.ADMIN));
            return warehouse;
        }

        List<String> lines = Files.readAllLines(path);
        for (String line : lines) {
            if (line.trim().isEmpty()) continue;

            if (line.startsWith("CASH:")) {
                String[] p = line.substring(5).split(";");
                warehouse.setCashRegister(new CashRegister(Double.parseDouble(p[0]), Double.parseDouble(p[1])));
            } else if (line.startsWith("USER:")) {
                String[] p = line.substring(5).split(";");
                warehouse.getUsers().add(new User(p[0], "1234", p[1], Role.valueOf(p[2])));
            } else if (line.startsWith("SUPPLIER:")) {
                String[] p = line.substring(9).split(";");
                warehouse.getPartners().add(new Supplier(p[0], p[1], p[2], p[3]));
            } else if (line.startsWith("CLIENT:")) {
                String[] p = line.substring(7).split(";");
                warehouse.getPartners().add(new Client(p[0], p[1], p[2], p[3]));
            } else if (line.startsWith("PRODUCT:")) {
                String[] p = line.substring(8).split(";");
                warehouse.getProducts().add(new Product(
                        p[0], p[1], Unit.valueOf(p[2]),
                        Double.parseDouble(p[3]), Double.parseDouble(p[4]),
                        Double.parseDouble(p[5]), Double.parseDouble(p[6])
                ));
            } else if (line.startsWith("INVOICE:")) {
                String[] p = line.substring(8).split(";");
                warehouse.getInvoices().add(new Invoice(
                        p[0], LocalDateTime.parse(p[1], Invoice.FORMATTER),
                        OperationType.valueOf(p[2]), p[3], p[4], p[5], p[6], p[7],
                        Double.parseDouble(p[8]), Double.parseDouble(p[9])
                ));
            }
        }

        if (warehouse.getUsers().isEmpty()) {
            warehouse.getUsers().add(new User("admin", "admin", "Главен Администратор", Role.ADMIN));
        }

        return warehouse;
    }
}