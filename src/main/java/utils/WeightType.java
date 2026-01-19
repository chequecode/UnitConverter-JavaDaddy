package utils;

public enum WeightType {
    KILOGRAM(1.0),
    POUNDS(16.38),
    UNCIAL(35.27);

    private final double unitToBase;

    WeightType(double unitToBase) {
        this.unitToBase = unitToBase;
    }

    public double getUnitToBase() {
        return unitToBase;
    }

    public double toKilogram(double value) { return value*unitToBase; }
    public double fromKilogram(double value) { return value/unitToBase; }
}
