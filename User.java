package TASK2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class User {
    String username;
    double balance;
    HashMap<String, Integer> portfolio;
    ArrayList<Transaction> history;

    User(String username, double balance) {
        this.username = username;
        this.balance = balance;
        this.portfolio = new HashMap<>();
        this.history = new ArrayList<>();
    }

    void buyStock(Stock stock, int quantity) {
        double cost = stock.price; if (balance >= cost) {
            balance -= cost;
            portfolio.put(stock.symbol, portfolio.getOrDefault(stock.symbol, 0) + quantity);
            history.add(new Transaction("BUY", stock, quantity));
            System.out.println("Bought " + quantity + " shares of " + stock.symbol);
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    void sellStock(Stock stock, int quantity) {
        int owned = portfolio.getOrDefault(stock.symbol, 0);
        if (owned >= quantity) {
            balance += stock.price * quantity;
            portfolio.put(stock.symbol, owned - quantity);
            history.add(new Transaction("SELL", stock, quantity));
            System.out.println("Sold " + quantity + " shares of " + stock.symbol);
        } else {
            System.out.println("Not enough shares to sell.");
        }
    }

    void showPortfolio(Map<String, Stock> market) {
        System.out.println("Portfolio of " + username);
        for (String symbol : portfolio.keySet()) {
            int qty = portfolio.get(symbol);
            double value = market.get(symbol).price * qty;
            System.out.println(symbol + ": " + qty + " shares, Value: ₹" + value);
        }
        System.out.println("Balance: ₹" + balance);
    }

    void showHistory() {
        System.out.println("Transaction History:");
        for (Transaction t : history) {
            System.out.println(t.type + " " + t.quantity + " of " + t.stock.symbol + " @ ₹" + t.stock.price);
        }
    }
}