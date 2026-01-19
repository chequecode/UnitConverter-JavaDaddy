package utils;

public enum LengthType {
    METER(1.0),
    KILOMETER(1000.0),
    MILE(1609.34);

    private final double unitToMeter;

    LengthType(double unitToMeter) {
        this.unitToMeter = unitToMeter;
    }
    public double getUnitToMeter() {
        return unitToMeter;
    }

    public double toMeter(double value) { return value*unitToMeter; }
    public double fromMeter(double value) { return value/unitToMeter; }
}
