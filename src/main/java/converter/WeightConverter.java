package converter;

import utils.ConvertException;
import utils.WeightType;

public class WeightConverter implements BaseConverter<WeightType> {

    @Override
    public double converter(double value, WeightType fromUnit, WeightType toUnit) throws ConvertException {
        if (fromUnit == null || toUnit == null) {
            throw new ConvertException("no null");
        }
        double toKilogram = fromUnit.toKilogram(value);
        return toUnit.fromKilogram(toKilogram);
    }
}
