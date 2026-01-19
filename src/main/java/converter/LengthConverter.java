package converter;

import utils.ConvertException;
import utils.LengthType;

public class LengthConverter implements BaseConverter<LengthType> {

    @Override
    public double converter(double value, LengthType fromUnit, LengthType toUnit) throws ConvertException {
        if (fromUnit == null || toUnit == null) {
            throw new ConvertException("no null");
        }
        double toMeter = fromUnit.toMeter(value);
        return toUnit.fromMeter(toMeter);
    }
}
