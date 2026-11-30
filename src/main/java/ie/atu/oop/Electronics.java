package ie.atu.oop;

public class Electronics extends Product{
    private int warrantyMonths;

    public Electronics(String name, double price, int warrantyMonths) {
        super(name, price);
        this.warrantyMonths = warrantyMonths;
    }

    public int getWarrantyMonths() { return warrantyMonths; }

    @Override
    public String toString() { return super.toString() + " | Warranty Duration: " + warrantyMonths; }

    @Override
    public double calculatePrice() { return getPrice() * 0.95; }
}
