import utils.ConvertException;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String in = scanner.nextLine();
            if (in.isBlank()) {
                System.out.println("must be no null");
                return;
            }
            String[] inData = in.split(" ");
            String category = inData[0].toString();
            double value = Double.parseDouble(inData[1]);
            String fromUnit = inData[2].toString();
            String toUnit = inData[3].toString();

            // как реализовать обработку введенного массива?

        } catch (ConvertException e) {
            System.out.println("invalid types" + e.getMessage());
        }
    }
}