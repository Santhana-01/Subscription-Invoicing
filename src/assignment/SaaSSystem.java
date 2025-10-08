package assignment;
import java.util.*;

public class SaaSSystem {
    private List<Plan> plans = new ArrayList<>();
    private List<Subscriber> subscribers = new ArrayList<>();
    private List<Subscr> subscriptions = new ArrayList<>();
    private List<Inv> invoices = new ArrayList<>();
    private List<Pay> payments = new ArrayList<>();
    private List<Adj> adjustments = new ArrayList<>();

    private int planId = 1, subId = 1, subscriptionId = 1, invoiceId = 1, paymentId = 1, adjustmentId = 1;

    public Plan createPlan(String name, double price, int duration) {
        Plan plan = new Plan(planId++, name, price, duration);
        plans.add(plan);
        return plan;
    }

    public Subscriber addSubscriber(String name) {
        Subscriber subscriber = new Subscriber(subId++, name);
        subscribers.add(subscriber);
        return subscriber;
    }

    public Subscr startSubscription(Subscriber subscriber, Plan plan) {
        Subscr subscription = new Subscr(subscriptionId++, subscriber, plan, new Date());
        subscriptions.add(subscription);
        return subscription;
    }

    public Inv generateInvoice(Subscr subscription) {
        Inv invoice = new Inv(invoiceId++, subscription, subscription.getPlan().getPrice());
        invoices.add(invoice);
        return invoice;
    }

    public Pay recordPayment(Inv invoice, double amount) {
        Pay payment = new Pay(paymentId++, invoice, amount);
        payments.add(payment);
        return payment;
    }

    public Adj applyAdjustment(Inv invoice, double amount) {
        Adj adjustment = new Adj(adjustmentId++, invoice, amount);
        adjustments.add(adjustment);
        adjustment.apply();
        return adjustment;
    }

    public void listSubscriptions() {
        for(Subscr s : subscriptions) {
            System.out.println(s);
        }
    }
}
