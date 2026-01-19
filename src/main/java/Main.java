import converter.LengthConverter;
import converter.TempConverter;
import converter.WeightConverter;
import utils.*;

import java.util.Scanner;

import static utils.Category.LENGTH;
import static utils.Category.TEMP;
import static utils.Category.WEIGHT;

public class Main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String in = scanner.nextLine();
            if (in.isBlank()) {
                System.out.println("must be no null");
                return;
            }
            String[] inData = in.split(" ");
            if (inData.length != 4) {
                System.out.println("must be at least 4 words");
                return;
            }

            String stringCategory = inData[0].toUpperCase();
            double value = 0;
            try {
                value = Double.parseDouble(inData[1]);
            } catch (NumberFormatException e) {
                System.out.println("wrong double format " + value);
                return;
            }
            String fromUnit = inData[2].toUpperCase();
            String toUnit = inData[3].toUpperCase();

            Category category = Category.valueOf(stringCategory);
            switch (category) {
                case LENGTH -> {
                    LengthConverter lengthConverter = new LengthConverter();
                    LengthType fromValue = LengthType.valueOf(fromUnit);
                    LengthType inValue = LengthType.valueOf(toUnit);
                    System.out.println(value + fromUnit + " = " + lengthConverter.converter(value, fromValue, inValue) + toUnit);
                }
                case TEMP -> {
                    TempConverter tempConverter = new TempConverter();
                    TempType fromValue = TempType.valueOf(fromUnit);
                    TempType inValue = TempType.valueOf(toUnit);
                    System.out.println(value + fromUnit + " = " + tempConverter.converter(value, fromValue, inValue) + toUnit);
                }
                case WEIGHT -> {
                    WeightConverter weightConverter = new WeightConverter();
                    WeightType fromValue = WeightType.valueOf(fromUnit);
                    WeightType inValue = WeightType.valueOf(toUnit);
                    System.out.println(value + fromUnit + " = " + weightConverter.converter(value, fromValue, inValue) + toUnit);
                }
            }
        } catch (ConvertException e) {
            System.out.println("invalid types" + e.getMessage());
        } catch (Exception e) {
            System.out.println("unknown error" + e.getMessage());
        }
    }
}