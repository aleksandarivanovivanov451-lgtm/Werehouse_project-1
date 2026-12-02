package my_project.models;

import java.util.ArrayList;
import java.util.List;

public class Warehouse {
    private String name;
    private CashRegister cashRegister;
    private List<User> users;
    private List<Partner> partners;
    private List<Product> products;
    private List<Invoice> invoices;

    public Warehouse(String name) {
        this.name = name;
        this.cashRegister = new CashRegister(10000.0, 500.0);// Начална каса по подразбиране
        this.users = new ArrayList<>();
        this.partners = new ArrayList<>();
        this.products = new ArrayList<>();
        this.invoices = new ArrayList<>();
    }

    public String getName() {return name;}

    public void setName(String name) {this.name = name;}

    public CashRegister getCashRegister() {return cashRegister;}

    public void setCashRegister(CashRegister cashRegister) {this.cashRegister = cashRegister;}

    public List<User> getUsers() {return users;}

    public List<Partner> getPartners() {return partners;}

    public List<Product> getProducts() {return products;}

    public List<Invoice> getInvoices() {return invoices;}
}
