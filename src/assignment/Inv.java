package assignment;
public class Inv {
    private int id;
    private Subscr subscription;
    private double amount;
    private boolean paid;

    public Inv(int id, Subscr subscription, double amount) {
        this.id = id;
        this.subscription = subscription;
        this.amount = amount;
        this.paid = false;
    }

    public int getId() { return id; }
    public Subscr getSubscription() { return subscription; }
    public double getAmount() { return amount; }
    public boolean isPaid() { return paid; }

    public void markPaid() { this.paid = true; }

    @Override
    public String toString() {
        return "Inv{id=" + id + ", subscription=" + subscription.getId() + ", amount=" + amount + ", paid=" + paid + "}";
    }
}
