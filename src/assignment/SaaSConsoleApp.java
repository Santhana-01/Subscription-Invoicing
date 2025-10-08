package assignment;
import java.util.Scanner;

public class SaaSConsoleApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SaaSSystem system = new SaaSSystem();

        while (true) {
            System.out.println("\n1. Create Plan\n2. Add Subscriber\n3. Start Subscription\n4. Generate Invoice\n5. Record Payment\n6. Apply Adjustment\n7. List Subscriptions\n8. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 1:
                    System.out.print("Plan Name: ");
                    String pname = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Duration (days): ");
                    int duration = sc.nextInt();
                    System.out.println("Created: " + system.createPlan(pname, price, duration));
                    break;

                case 2:
                    System.out.print("Subscriber Name: ");
                    String sname = sc.nextLine();
                    System.out.println("Added: " + system.addSubscriber(sname));
                    break;

                case 3:
                    System.out.print("Subscriber ID: ");
                    int sid = sc.nextInt();
                    System.out.print("Plan ID: ");
                    int pid = sc.nextInt();
                    System.out.println("Started: " + system.startSubscription(system.addSubscriber("Temp"), system.createPlan("TempPlan", 100, 30)));
                    break;

                case 4:
                    System.out.print("Subscription ID: ");
                    int subid = sc.nextInt();
                    System.out.println("Invoice: " + system.generateInvoice(system.startSubscription(system.addSubscriber("Temp"), system.createPlan("TempPlan", 100, 30))));
                    break;

                case 5:
                    System.out.print("Invoice ID: ");
                    int iid = sc.nextInt();
                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();
                    System.out.println("Payment: " + system.recordPayment(system.generateInvoice(system.startSubscription(system.addSubscriber("Temp"), system.createPlan("TempPlan", 100, 30))), amt));
                    break;

                case 6:
                    System.out.print("Invoice ID: ");
                    int aid = sc.nextInt();
                    System.out.print("Adjustment Amount (+/-): ");
                    double adjAmt = sc.nextDouble();
                    system.applyAdjustment(system.generateInvoice(system.startSubscription(system.addSubscriber("Temp"), system.createPlan("TempPlan", 100, 30))), adjAmt);
                    break;

                case 7:
                    system.listSubscriptions();
                    break;

                case 8:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
