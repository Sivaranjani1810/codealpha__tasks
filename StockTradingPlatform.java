import java.util.*;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class StockTradingPlatform {

    static HashMap<String, Integer> portfolio = new HashMap<>();
    static double balance = 100000; // Initial Balance

    public static void displayMarket(ArrayList<Stock> stocks) {
        System.out.println("\n--- Market Data ---");
        for (Stock stock : stocks) {
            System.out.println(stock.name + " : ₹" + stock.price);
        }
    }

    public static void buyStock(ArrayList<Stock> stocks, String stockName, int quantity) {
        for (Stock stock : stocks) {
            if (stock.name.equalsIgnoreCase(stockName)) {

                double cost = stock.price * quantity;

                if (cost <= balance) {
                    balance -= cost;

                    portfolio.put(
                            stock.name,
                            portfolio.getOrDefault(stock.name, 0) + quantity);

                    System.out.println("Stock Purchased Successfully!");
                } else {
                    System.out.println("Insufficient Balance!");
                }
                return;
            }
        }
        System.out.println("Stock Not Found!");
    }

    public static void sellStock(ArrayList<Stock> stocks, String stockName, int quantity) {

        if (!portfolio.containsKey(stockName)
                || portfolio.get(stockName) < quantity) {

            System.out.println("Not enough shares to sell!");
            return;
        }

        for (Stock stock : stocks) {
            if (stock.name.equalsIgnoreCase(stockName)) {

                balance += stock.price * quantity;

                portfolio.put(
                        stockName,
                        portfolio.get(stockName) - quantity);

                System.out.println("Stock Sold Successfully!");
                return;
            }
        }
    }

    public static void displayPortfolio() {

        System.out.println("\n--- Portfolio ---");

        if (portfolio.isEmpty()) {
            System.out.println("No Stocks Purchased Yet!");
        } else {
            for (String stock : portfolio.keySet()) {
                System.out.println(stock + " : " + portfolio.get(stock) + " shares");
            }
        }

        System.out.println("Available Balance: ₹" + balance);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Stock> stocks = new ArrayList<>();

        stocks.add(new Stock("TCS", 3500));
        stocks.add(new Stock("INFY", 1600));
        stocks.add(new Stock("RELIANCE", 2800));
        stocks.add(new Stock("HDFC", 1800));

        int choice;

        do {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayMarket(stocks);
                    break;

                case 2:
                    System.out.print("Enter Stock Name: ");
                    String stockToBuy = sc.next();

                    System.out.print("Enter Quantity: ");
                    int buyQty = sc.nextInt();

                    buyStock(stocks, stockToBuy, buyQty);
                    break;

                case 3:
                    System.out.print("Enter Stock Name: ");
                    String stockToSell = sc.next();

                    System.out.print("Enter Quantity: ");
                    int sellQty = sc.nextInt();

                    sellStock(stocks, stockToSell, sellQty);
                    break;

                case 4:
                    displayPortfolio();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}