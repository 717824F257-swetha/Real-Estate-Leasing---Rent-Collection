package assignment;
import java.time.LocalDate;

public class MaintenanceRequest {
    private int requestId;
    private Tenant tenant;
    private Unit unit;
    private String description;
    private String status;
    private LocalDate requestDate;

    public MaintenanceRequest(int requestId, Tenant tenant, Unit unit, String description) {
        this.requestId = requestId;
        this.tenant = tenant;
        this.unit = unit;
        this.description = description;
        this.status = "Pending";
        this.requestDate = LocalDate.now();
    }

    public void resolveRequest() {
        this.status = "Resolved";
    }

    @Override
    public String toString() {
        return "Request ID: " + requestId + ", Tenant: " + tenant.getName() +
                ", Unit: " + unit.getUnitNumber() + ", Desc: " + description +
                ", Status: " + status + ", Date: " + requestDate;
    }
}
