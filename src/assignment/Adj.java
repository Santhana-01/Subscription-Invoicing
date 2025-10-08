package assignment;
public class Adj {
    private int id;
    private Inv invoice;
    private double amount; // positive = extra charge, negative = discount

    public Adj(int id, Inv invoice, double amount) {
        this.id = id;
        this.invoice = invoice;
        this.amount = amount;
    }

    public void apply() {
        double newAmount = invoice.getAmount() + amount;
        System.out.println("Adjustment applied: " + amount + ", New Invoice Amount = " + newAmount);
    }
}
