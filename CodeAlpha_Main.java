import java.util.*;
import java.io.*;


class Stock {
    private String symbol;
    private double price;

    public Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }

    public String getSymbol() {
        return symbol;
    }

    public double getPrice() {
        return price;
    }

    public void display() {
        System.out.println(symbol + " : ₹" + price);
    }
}

class Transaction {
    String symbol, type;
    int quantity;
    double price;

    public Transaction(String symbol, String type, int quantity, double price) {
        this.symbol = symbol;
        this.type = type;
        this.quantity = quantity;
        this.price = price;
    }

    public void display() {
        System.out.println(type + " | " + symbol +
                " | Qty: " + quantity + " | Price: ₹" + price);
    }
}

class Portfolio {
    private Map<String, Integer> holdings = new HashMap<>();

    public void buy(String symbol, int qty) {
        holdings.put(symbol, holdings.getOrDefault(symbol, 0) + qty);
    }

    public void sell(String symbol, int qty) {
        if (holdings.containsKey(symbol)) {
            int remain = holdings.get(symbol) - qty;
            if (remain <= 0)
                holdings.remove(symbol);
            else
                holdings.put(symbol, remain);
        }
    }

    public void display() {
        System.out.println("\n📊 Portfolio:");
        if (holdings.isEmpty()) {
            System.out.println("No stocks owned");
        } else {
            for (String s : holdings.keySet()) {
                System.out.println(s + " -> " + holdings.get(s) + " shares");
            }
        }
    }

    public Map<String, Integer> getHoldings() {
        return holdings;
    }
}


class User {
    private String name;
    private double balance;
    private Portfolio portfolio;
    private List<Transaction> history;

    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
        this.portfolio = new Portfolio();
        this.history = new ArrayList<>();
    }

    public void buyStock(Stock stock, int qty) {
        double cost = stock.getPrice() * qty;
        if (balance >= cost) {
            balance -= cost;
            portfolio.buy(stock.getSymbol(), qty);
            history.add(new Transaction(stock.getSymbol(), "BUY", qty, stock.getPrice()));
            System.out.println("✅ Stock bought successfully");
        } else {
            System.out.println("❌ Insufficient balance");
        }
    }

    public void sellStock(Stock stock, int qty) {
        portfolio.sell(stock.getSymbol(), qty);
        balance += stock.getPrice() * qty;
        history.add(new Transaction(stock.getSymbol(), "SELL", qty, stock.getPrice()));
        System.out.println("✅ Stock sold successfully");
    }

    public void showPortfolio() {
        portfolio.display();
        System.out.println("Balance: ₹" + balance);
    }

    public void showHistory() {
        System.out.println("\n📜 Transaction History:");
        for (Transaction t : history)
            t.display();
    }

    public void saveToFile() {
        try {
            FileWriter fw = new FileWriter("portfolio.txt");
            fw.write("Balance: " + balance + "\n");
            for (String s : portfolio.getHoldings().keySet()) {
                fw.write(s + " " + portfolio.getHoldings().get(s) + "\n");
            }
            fw.close();
        } catch (IOException e) {
            System.out.println("File save error");
        }
    }
}

/* -------- Main Class -------- */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Stock[] market = {
            new Stock("TATA", 850),
            new Stock("INFY", 1450),
            new Stock("RELIANCE", 2600)
        };

        User user = new User("Sanket", 100000);

        int choice;
        do {
            System.out.println("\n1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    for (int i = 0; i < market.length; i++) {
                        System.out.print(i + ". ");
                        market[i].display();
                    }
                    break;

                case 2:
                    System.out.print("Enter stock index & quantity: ");
                    user.buyStock(market[sc.nextInt()], sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter stock index & quantity: ");
                    user.sellStock(market[sc.nextInt()], sc.nextInt());
                    break;

                case 4:
                    user.showPortfolio();
                    break;

                case 5:
                    user.showHistory();
                    break;
            }
        } while (choice != 6);

        user.saveToFile();
        System.out.println("\n📁 Portfolio saved. Program ended.");
        sc.close();
    }
}
