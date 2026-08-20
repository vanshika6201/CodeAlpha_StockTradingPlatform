package stocktrading;

import java.util.HashMap;
import java.util.Map;

public class User {

    private String name;
    private double balance;
    private Map<String, Integer> portfolio;

    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
        portfolio = new HashMap<>();
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void buyStock(Stock stock, int quantity) {

        double totalCost = stock.getPrice() * quantity;

        if (totalCost > balance) {
            System.out.println("Insufficient balance!");
            return;
        }

        balance -= totalCost;

        portfolio.put(
            stock.getSymbol(),
            portfolio.getOrDefault(stock.getSymbol(), 0) + quantity
        );

        System.out.println(
            "Successfully bought " + quantity +
            " shares of " + stock.getSymbol()
        );
    }

    public void sellStock(Stock stock, int quantity) {

        int owned = portfolio.getOrDefault(stock.getSymbol(), 0);

        if (owned < quantity) {
            System.out.println("You don't own enough shares!");
            return;
        }

        double totalValue = stock.getPrice() * quantity;

        balance += totalValue;

        portfolio.put(
            stock.getSymbol(),
            owned - quantity
        );

        System.out.println(
            "Successfully sold " + quantity +
            " shares of " + stock.getSymbol()
        );
    }

    public void displayPortfolio() {

        System.out.println("\n----- PORTFOLIO -----");

        if (portfolio.isEmpty()) {
            System.out.println("No stocks owned.");
        } else {

            for (Map.Entry<String, Integer> entry : portfolio.entrySet()) {

                System.out.println(
                    entry.getKey() +
                    " : " +
                    entry.getValue() +
                    " shares"
                );
            }
        }

        System.out.println("Available Balance: ₹" + balance);
    }
}