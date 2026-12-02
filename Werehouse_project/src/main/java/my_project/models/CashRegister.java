package my_project.models;

import my_project.Exception.InsufficientFundsException;
import my_project.Exception.InsufficientStockException;
import my_project.observer.StockAlertListener;

import java.util.ArrayList;
import java.util.List;

public class CashRegister {
    private double balance;
    private double criticalMinimum;
    private final List<StockAlertListener> listeners = new ArrayList<>();

    public CashRegister(double balance, double criticalMinimum) {
        this.balance = balance;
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

    private void deposit(double amount){
        if (amount <=0) throw new IllegalArgumentException("Сумата трябва да е положителна.");
        this.balance+=amount;
    }

    public void withdraw(double amount) throws InsufficientStockException{
        if (amount<=0) throw new IllegalArgumentException("Сумата трябва да е положителна.");
        if (this.balance < amount){
            notifyListener("Липса на пари в картата: " + String.format("%.2f", amount) + " EUR., налични " + String.format("%.2f", balance)+ " EUR. ");
            throw new InsufficientFundsException("Недостатъчна наличност в касата!");
        }
        this.balance-=amount;
        checkCriticalLevel();
    }

    private void checkCriticalLevel(){
        if (this.balance == 0){
            notifyListener("ПРАЗНА КАСА: Паричната наличност е 0.00 лв.!");
        }else if (this.balance<=this.criticalMinimum){
            notifyListener("КРИТИЧЕН МИНИМУМ В КАСАТА: Наличност"  + String.format("%.2f", balance) + " лв.");
        }
    }

    public double getBalance() {return balance;}

    public double getCriticalMinimum() {return criticalMinimum;}

    public void setCriticalMinimum(double criticalMinimum) {this.criticalMinimum = criticalMinimum;}
}
