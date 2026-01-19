package converter;

import utils.ConvertException;

public interface BaseConverter<T> {

    double converter(double value, T fromUnit, T toUnit) throws ConvertException;
}
