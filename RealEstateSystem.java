package assignment;
import java.time.LocalDate;
import java.util.*;

public class RealEstateSystem {
    private static Scanner sc = new Scanner(System.in);
    private static List<Property> properties = new ArrayList<>();
    private static List<Unit> units = new ArrayList<>();
    private static List<Tenant> tenants = new ArrayList<>();
    private static List<Lease> leases = new ArrayList<>();
    private static List<RentInvoice> invoices = new ArrayList<>();
    private static List<Payment> payments = new ArrayList<>();
    private static List<MaintenanceRequest> requests = new ArrayList<>();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== Real Estate Leasing & Rent Collection System ===");
            System.out.println("1. Add Property");
            System.out.println("2. Add Unit");
            System.out.println("3. Add Tenant");
            System.out.println("4. Create Lease");
            System.out.println("5. Generate Invoice");
            System.out.println("6. Record Payment");
            System.out.println("7. Log Maintenance");
            System.out.println("8. Display Units");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addProperty();
                case 2 -> addUnit();
                case 3 -> addTenant();
                case 4 -> createLease();
                case 5 -> generateInvoice();
                case 6 -> recordPayment();
                case 7 -> logMaintenance();
                case 8 -> displayUnits();
                case 9 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 9);
    }

    private static void addProperty() {
        System.out.print("Enter Property ID: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Property Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Address: ");
        String address = sc.nextLine();
        properties.add(new Property(id, name, address));
        System.out.println("Property added successfully!");
    }

    private static void addUnit() {
        System.out.print("Enter Unit ID: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Unit Number: ");
        String number = sc.nextLine();
        System.out.print("Enter Property ID: ");
        int pid = sc.nextInt();
        Property property = properties.stream().filter(p -> p.getPropertyId() == pid).findFirst().orElse(null);
        if (property == null) {
            System.out.println("Property not found!");
            return;
        }
        units.add(new Unit(id, number, property));
        System.out.println("Unit added successfully!");
    }

    private static void addTenant() {
        System.out.print("Enter Tenant ID: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Tenant Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();
        tenants.add(new Tenant(id, name, phone));
        System.out.println("Tenant added successfully!");
    }

    private static void createLease() {
        System.out.print("Enter Lease ID: ");
        int id = sc.nextInt();
        System.out.print("Enter Tenant ID: ");
        int tid = sc.nextInt();
        System.out.print("Enter Unit ID: ");
        int uid = sc.nextInt();
        System.out.print("Enter Monthly Rent: ");
        double rent = sc.nextDouble();
        sc.nextLine();

        Tenant tenant = tenants.stream().filter(t -> t.getTenantId() == tid).findFirst().orElse(null);
        Unit unit = units.stream().filter(u -> u.getUnitId() == uid).findFirst().orElse(null);

        if (tenant == null || unit == null) {
            System.out.println("Invalid tenant or unit!");
            return;
        }

        try {
            Lease lease = new Lease(id, tenant, unit, LocalDate.now(), LocalDate.now().plusMonths(12), rent);
            leases.add(lease);
            System.out.println("Lease created successfully!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void generateInvoice() {
        System.out.print("Enter Invoice ID: ");
        int id = sc.nextInt();
        System.out.print("Enter Lease ID: ");
        int lid = sc.nextInt();
        Lease lease = leases.stream().filter(l -> l.getLeaseId() == lid).findFirst().orElse(null);
        if (lease == null) {
            System.out.println("Lease not found!");
            return;
        }
        RentInvoice invoice = new RentInvoice(id, lease, LocalDate.now().plusDays(30));
        invoices.add(invoice);
        System.out.println("Invoice generated: " + invoice);
    }

    private static void recordPayment() {
        System.out.print("Enter Payment ID: ");
        int id = sc.nextInt();
        System.out.print("Enter Invoice ID: ");
        int iid = sc.nextInt();
        System.out.print("Enter Amount Paid: ");
        double amt = sc.nextDouble();

        RentInvoice invoice = invoices.stream().filter(inv -> inv.toString().contains("Invoice ID: " + iid)).findFirst().orElse(null);
        if (invoice == null) {
            System.out.println("Invoice not found!");
            return;
        }

        Payment payment = new Payment(id, invoice, amt, LocalDate.now());
        payments.add(payment);
        System.out.println("Payment recorded: " + payment);
    }

    private static void logMaintenance() {
        System.out.print("Enter Request ID: ");
        int id = sc.nextInt();
        System.out.print("Enter Tenant ID: ");
        int tid = sc.nextInt();
        System.out.print("Enter Unit ID: ");
        int uid = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Description: ");
        String desc = sc.nextLine();

        Tenant tenant = tenants.stream().filter(t -> t.getTenantId() == tid).findFirst().orElse(null);
        Unit unit = units.stream().filter(u -> u.getUnitId() == uid).findFirst().orElse(null);

        if (tenant == null || unit == null) {
            System.out.println("Invalid tenant or unit!");
            return;
        }

        MaintenanceRequest req = new MaintenanceRequest(id, tenant, unit, desc);
        requests.add(req);
        System.out.println("Request logged: " + req);
    }

    private static void displayUnits() {
        System.out.println("=== Units List ===");
        for (Unit u : units) {
            System.out.println(u);
        }
    }
}

