import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.Locale;

public class TemperatureAnalysis {
    public static void main(String[] args) {

        List<Double> temperatures = new ArrayList<>();

        try (Scanner scanner = new Scanner(new File("temperatures.txt"))) {
            scanner.useLocale(Locale.US);

            while (scanner.hasNextDouble()) {
                temperatures.add(scanner.nextDouble());
            }

            if (temperatures.isEmpty()) {
                System.out.println("No temperature readings.");
                return;
            }

            double max = Collections.max(temperatures);
            double min = Collections.min(temperatures);

            double sum = 0;

            for (double temperature : temperatures) {
                sum += temperature;
            }

            double average = sum / temperatures.size();

            System.out.println("Maximum: " + max);
            System.out.println("Minimum: " + min);
            System.out.println("Average: " + average);

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }
}