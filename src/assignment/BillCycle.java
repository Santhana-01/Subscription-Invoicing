package assignment;
import java.util.Date;

public class BillCycle {
    private int id;
    private Subscr subscription;
    private Date startDate;
    private Date endDate;

    public BillCycle(int id, Subscr subscription, Date startDate, Date endDate) {
        this.id = id;
        this.subscription = subscription;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public int getId() { return id; }
    public Subscr getSubscription() { return subscription; }
    public Date getStartDate() { return startDate; }
    public Date getEndDate() { return endDate; }
}
