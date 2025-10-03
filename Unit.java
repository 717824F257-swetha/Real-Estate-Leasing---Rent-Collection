package assignment;

public class Unit {
    private int unitId;
    private String unitNumber;
    private boolean occupied;
    private Property property;

    public Unit(int unitId, String unitNumber, Property property) {
        this.unitId = unitId;
        this.unitNumber = unitNumber;
        this.property = property;
        this.occupied = false; // initially vacant
    }

    public int getUnitId() { return unitId; }
    public String getUnitNumber() { return unitNumber; }
    public Property getProperty() { return property; }
    public boolean isOccupied() { return occupied; }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    @Override
    public String toString() {
        return "Unit ID: " + unitId + ", Number: " + unitNumber + ", Property: " + property.getName() +
                ", Occupied: " + (occupied ? "Yes" : "No");
    }
}
