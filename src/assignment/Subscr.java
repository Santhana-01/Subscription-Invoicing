package assignment;
import java.util.Date;

public class Subscr {
    private int id;
    private Subscriber subscriber;
    private Plan plan;
    private Date startDate;
    private boolean active;

    public Subscr(int id, Subscriber subscriber, Plan plan, Date startDate) {
        this.id = id;
        this.subscriber = subscriber;
        this.plan = plan;
        this.startDate = startDate;
        this.active = true;
    }

    public int getId() { return id; }
    public Subscriber getSubscriber() { return subscriber; }
    public Plan getPlan() { return plan; }
    public Date getStartDate() { return startDate; }
    public boolean isActive() { return active; }

    public void suspend() { this.active = false; }
    public void activate() { this.active = true; }

    @Override
    public String toString() {
        return "Subscr{id=" + id + ", subscriber=" + subscriber.getName() + ", plan=" + plan.getName() +
               ", active=" + active + "}";
    }
}
