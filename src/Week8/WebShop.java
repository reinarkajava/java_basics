package Week8;

import java.util.*;

// Exercise 12.1 - 12.3: Storehouse
class Storehouse {
    private Map<String, Integer> prices;
    private Map<String, Integer> stocks;

    public Storehouse() {
        this.prices = new HashMap<String, Integer>();
        this.stocks = new HashMap<String, Integer>();
    }

    public void addProduct(String product, int price, int stock) {
        this.prices.put(product, price);
        this.stocks.put(product, stock);
    }

    public int price(String product) {
        return this.prices.getOrDefault(product, -99);
    }

    public int stock(String product) {
        return this.stocks.getOrDefault(product, 0);
    }

    public boolean take(String product) {
        int currentStock = this.stock(product);
        if (currentStock > 0) {
            this.stocks.put(product, currentStock - 1);
            return true;
        }
        return false;
    }

    public Set<String> products() {
        return this.prices.keySet();
    }
}

// Exercise 12.4: Purchase
class Purchase {
    private String product;
    private int amount;
    private int unitPrice;

    public Purchase(String product, int amount, int unitPrice) {
        this.product = product;
        this.amount = amount;
        this.unitPrice = unitPrice;
    }

    public int price() {
        return this.amount * this.unitPrice;
    }

    public void increaseAmount() {
        this.amount++;
    }

    @Override
    public String toString() {
        return this.product + ": " + this.amount;
    }
}

// Exercise 12.5 - 12.7: Shopping Basket
class ShoppingBasket {
    private Map<String, Purchase> basket;

    public ShoppingBasket() {
        this.basket = new HashMap<String, Purchase>();
    }

    public void add(String product, int price) {
        if (this.basket.containsKey(product)) {
            this.basket.get(product).increaseAmount();
        } else {
            this.basket.put(product, new Purchase(product, 1, price));
        }
    }

    public int price() {
        int total = 0;
        for (Purchase p : this.basket.values()) {
            total += p.price();
        }
        return total;
    }

    public void print() {
        for (Purchase p : this.basket.values()) {
            System.out.println(p);
        }
    }
}

// Exercise 12.8: Shop logic and Main
class Shop {
    private Storehouse store;
    private Scanner reader;

    public Shop(Storehouse store, Scanner reader) {
        this.store = store;
        this.reader = reader;
    }

    public void manage(String customer) {
        ShoppingBasket basket = new ShoppingBasket();
        System.out.println("Welcome to our shop " + customer);
        System.out.println("below is our sale offer:");

        for (String product : store.products()) {
            System.out.println(product);
        }

        while (true) {
            System.out.print("what do you want to buy (press enter to pay):");
            String product = reader.nextLine();
            if (product.isEmpty()) {
                break;
            }

            // Check availability and update both store and basket
            if (this.store.stock(product) > 0) {
                this.store.take(product);
                basket.add(product, this.store.price(product));
            }
        }

        System.out.println("your purchases are:");
        basket.print();
        System.out.println("basket price: " + basket.price());
    }
}

public class WebShop {
    public static void main(String[] args) {
        Storehouse store = new Storehouse();
        store.addProduct("coffee", 5, 10);
        store.addProduct("milk", 3, 20);
        store.addProduct("milkbutter", 2, 55);
        store.addProduct("bread", 7, 8);

        Shop shop = new Shop(store, new Scanner(System.in));
        shop.manage("Pekka");
    }
}