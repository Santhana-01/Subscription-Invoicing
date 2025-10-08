package assignment;
public class Pay {
    private int id;
    private Inv invoice;
    private double amount;

    public Pay(int id, Inv invoice, double amount) {
        this.id = id;
        this.invoice = invoice;
        this.amount = amount;
        if(amount >= invoice.getAmount()) {
            invoice.markPaid();
        }
    }

    @Override
    public String toString() {
        return "Pay{id=" + id + ", invoiceId=" + invoice.getId() + ", amount=" + amount + "}";
    }
}
