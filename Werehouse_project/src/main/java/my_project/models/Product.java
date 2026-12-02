package my_project.models;

import my_project.Exception.InsufficientStockException;
import my_project.enums.Unit;
import my_project.observer.StockAlertListener;

import java.util.ArrayList;
import java.util.List;

public class Product {
    private String id;
    private String name;
    private Unit unit;
    private double purchasePrice; // Доставна цена
    private double sellingPrice; // Продажна цена
    private double quantity; //количество
    private double criticalMinimum; //опасен минимум

    private final List<StockAlertListener> listeners = new ArrayList<>();

    public Product(String id, String name, Unit unit, double purchasePrice, double sellingPrice, double quantity, double criticalMinimum) {
        this.id = id;
        this.name = name;
        this.unit = unit;
        this.purchasePrice = purchasePrice;
        this.sellingPrice = sellingPrice;
        this.quantity = quantity;
        this.criticalMinimum = criticalMinimum;
    }

    public void addListener(StockAlertListener listener){
        listeners.add(listener);
    }

    private void notifyListener(String msg){
        for (StockAlertListener listener : listeners){
            listener.onAlert(msg);
        }
    }

    // Приемане на стока
    public void increaseQuantity(double amount){
        if (amount <= 0) throw new IllegalArgumentException("Количеството трябва да е положително.");
        this.quantity+=amount;
    }

    public void decreaseQuantity(double amount) throws InsufficientStockException{
        if (amount<=0) throw new IllegalArgumentException("Количествоито трябва да е положително!");
        if (this.quantity<amount){
            notifyListener("Липса на стока: Опит за изписване на " + amount + " " + unit + " от " + name + " (Налични: " + quantity + ") ");
            throw new InsufficientStockException("Недостатъчна наличност от " + name + " ! Налични: " + quantity + " " + unit );
        }
        this.quantity -=amount;
        checkCriticalLevel();
    }

    public void checkCriticalLevel(){
        if (this.quantity == 0){
            notifyListener("Изчерпана стока: " + name);
        } else if (this.quantity<=this.criticalMinimum) {
            notifyListener("Критичен минимум: " + name);
        }
    }

    public String getId() {return id;}

    public String getName() {return name;}

    public Unit getUnit() {return unit;}

    public double getPurchasePrice() {return purchasePrice;}

    public double getSellingPrice() {return sellingPrice;}

    public double getQuantity() {return quantity;}

    public double getCriticalMinimum() {return criticalMinimum;}

    public List<StockAlertListener> getListeners() {return listeners;}

    public void setSellingPrice(double sellingPrice) {
        this.sellingPrice = sellingPrice;
    }

    @Override
    public String toString() {
        return name + " (" + quantity + " " + unit + ")";
    }
}

