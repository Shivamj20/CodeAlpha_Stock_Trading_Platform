package TASK2;

public class Transaction {
    String type;
    Stock stock;
    int quantity;
    double total;

    Transaction(String type, Stock stock, int quantity) {
        this.type = type;
        this.stock = stock;
        this.quantity = quantity;
        this.total = stock.price * quantity;
    }
}
