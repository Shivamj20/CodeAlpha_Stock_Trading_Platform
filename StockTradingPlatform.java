package TASK2;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StockTradingPlatform {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, Stock> market = new HashMap<>();
        market.put("TCS", new Stock("TCS", "Tata Consultancy", 3600.0));
        market.put("INFY", new Stock("INFY", "Infosys", 1450.0));
        market.put("RELI", new Stock("RELI", "Reliance", 2800.0));

        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        User user = new User(username, 100000.0);

        while (true) {
            System.out.println("\n1. View Market\n2. Buy Stock\n3. Sell Stock\n4. View Portfolio\n5. View History\n6. Exit");
            System.out.print("Choose option: ");
            int choice = Integer.parseInt(scanner.nextLine());

            if (choice == 1) {
                System.out.println("Market Data:");
                for (Stock s : market.values()) {
                    System.out.println(s.symbol + " - " + s.name + ": ₹" + s.price);
                }
            } else if (choice == 2) {
                System.out.print("Enter stock symbol to buy: ");
                String symbol = scanner.nextLine();
                System.out.print("Enter quantity: ");
                int qty = Integer.parseInt(scanner.nextLine());
                if (market.containsKey(symbol)) {
                    user.buyStock(market.get(symbol), qty);
                } else {
                    System.out.println("Invalid symbol.");
                }
            } else if (choice == 3) {
                System.out.print("Enter stock symbol to sell: ");
                String symbol = scanner.nextLine();
                System.out.print("Enter quantity: ");
                int qty = Integer.parseInt(scanner.nextLine());
                if (market.containsKey(symbol)) {
                    user.sellStock(market.get(symbol), qty);
                } else {
                    System.out.println("Invalid symbol.");
                }
            } else if (choice == 4) {
                user.showPortfolio(market);
            } else if (choice == 5) {
                user.showHistory();
            } else if (choice == 6) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}
