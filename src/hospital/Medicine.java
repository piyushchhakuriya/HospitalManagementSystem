package hospital;

public class Medicine {
    private String name;
    private int stock;
    private double price;

    public Medicine(String name, int stock, double price) {
        this.name = name;
        this.stock = stock;
        this.price = price;
    }

    public String getName() { return name; }
    public int getStock() { return stock; }
    public double getPrice() { return price; }

    public void setStock(int s) { this.stock = s; }

    @Override
    public String toString() {
        return String.format("Medicine{name='%s', stock=%d, price=%.2f}", name, stock, price);
    }
}
