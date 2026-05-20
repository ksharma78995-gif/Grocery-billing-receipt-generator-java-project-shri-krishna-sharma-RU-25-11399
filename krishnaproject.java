import java.util.*;


class Item {
    private String name;
    private double price;
    private int quantity;

    public Item(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotal() {
        return price * quantity;
    }
}


class Bill {
    private Item[] items;

    public Bill(Item[] items) {
        this.items = items;
    }

    public void generateReceipt() {
        double total = 0;

        StringBuilder receipt = new StringBuilder();

        receipt.append("------ Grocery Bill ------\n");
        receipt.append(String.format("%-10s %-10s %-10s %-10s\n", "Item", "Price", "Qty", "Total"));

        for (Item item : items) {
            double itemTotal = item.getTotal();
            total += itemTotal;

            receipt.append(String.format("%-10s %-10.2f %-10d %-10.2f\n",
                    item.getName(),
                    item.getPrice(),
                    item.getQuantity(),
                    itemTotal));
        }

        double tax = total * 0.05; // 5% tax
        double grandTotal = total + tax;

        receipt.append("\n");
        receipt.append("Total: " + total + "\n");
        receipt.append("Tax (5%): " + tax + "\n");
        receipt.append("Grand Total: " + grandTotal + "\n");
        System.out.println(receipt.toString());
    }
}

public class krishnaproject {
    public static void main(String[] args) {

        Item[] items = {
                new Item("Rice", 50, 2),
                new Item("Milk", 30, 3),
                new Item("Bread", 25, 1),
                new Item("Eggs", 10, 12)
        };

        Bill bill = new Bill(items);
        bill.generateReceipt();
    }
}