package assignment;
import java.time.LocalDate;

public class Lease {
    private int leaseId;
    private Tenant tenant;
    private Unit unit;
   /* private LocalDate startDate;
    private LocalDate endDate;*/
    private double monthlyRent;
    private boolean active;

    public Lease(int leaseId, Tenant tenant, Unit unit, LocalDate startDate, LocalDate endDate, double monthlyRent) {
        if (unit.isOccupied()) {
            throw new IllegalStateException("Unit already occupied. Cannot create lease.");
        }
        this.leaseId = leaseId;
        this.tenant = tenant;
        this.unit = unit;
        this.startDate = startDate;
        this.endDate = endDate;
        this.monthlyRent = monthlyRent;
        this.active = true;
        unit.setOccupied(true);
    }
    public int getLeaseId() { return leaseId; }
    public Tenant getTenant() { return tenant; }
    public Unit getUnit() { return unit; }
    public double getMonthlyRent() { return monthlyRent; }
    public boolean isActive() { return active; }

    public void terminateLease() {
        this.active = false;
        unit.setOccupied(false);
    }

    @Override
    public String toString() {
        return "Lease ID: " + leaseId + ", Tenant: " + tenant.getName() +
                ", Unit: " + unit.getUnitNumber() + ", Rent: " + monthlyRent +
                ", Active: " + (active ? "Yes" : "No");
    }
}
