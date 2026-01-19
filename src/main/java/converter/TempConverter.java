package converter;

import utils.ConvertException;
import utils.TempType;

public class TempConverter implements BaseConverter<TempType>{
    @Override
    public double converter(double value, TempType fromUnit, TempType toUnit) throws ConvertException {
        if (fromUnit == null || toUnit == null) {
            throw new ConvertException("no null");
        }
        double celsius;
        switch (fromUnit) {
            case KELVIN -> celsius = value - 273.15;
            case CELSIUS -> celsius = value;
            case FAHRENHEIT -> celsius = (value - 32) * 5.0/9.0;
            default -> throw new ConvertException("unknown unit" + fromUnit);
        }
        switch (toUnit) {
            case KELVIN -> {
                return celsius + 273.15;
            }
            case CELSIUS -> {
                return celsius;
            }
            case FAHRENHEIT -> {
                return celsius * 9.0/5.0 + 32;
            }
            default -> throw new ConvertException("unknown unit" + toUnit);
        }
    }
}
