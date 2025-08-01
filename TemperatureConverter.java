import java.util.Scanner;

public class TemperatureConverter {

    // Conversion formulas
    public static double celsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    public static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    public static double celsiusToKelvin(double c) {
        return c + 273.15;
    }

    public static double kelvinToCelsius(double k) {
        return k - 273.15;
    }

    public static double fahrenheitToKelvin(double f) {
        return celsiusToKelvin(fahrenheitToCelsius(f));
    }

    public static double kelvinToFahrenheit(double k) {
        return celsiusToFahrenheit(kelvinToCelsius(k));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        double inputTemp, convertedTemp;

        System.out.println("==== Temperature Converter ====");

        do {
            System.out.println("\nSelect Conversion Type:");
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Fahrenheit to Celsius");
            System.out.println("3. Celsius to Kelvin");
            System.out.println("4. Kelvin to Celsius");
            System.out.println("5. Fahrenheit to Kelvin");
            System.out.println("6. Kelvin to Fahrenheit");
            System.out.println("7. Exit");

            System.out.print("Enter your choice (1–7): ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 6) {
                System.out.print("Enter temperature: ");
                inputTemp = sc.nextDouble();

                switch (choice) {
                    case 1:
                        convertedTemp = celsiusToFahrenheit(inputTemp);
                        System.out.printf("Result: %.2f °F\n", convertedTemp);
                        break;
                    case 2:
                        convertedTemp = fahrenheitToCelsius(inputTemp);
                        System.out.printf("Result: %.2f °C\n", convertedTemp);
                        break;
                    case 3:
                        convertedTemp = celsiusToKelvin(inputTemp);
                        System.out.printf("Result: %.2f K\n", convertedTemp);
                        break;
                    case 4:
                        convertedTemp = kelvinToCelsius(inputTemp);
                        System.out.printf("Result: %.2f °C\n", convertedTemp);
                        break;
                    case 5:
                        convertedTemp = fahrenheitToKelvin(inputTemp);
                        System.out.printf("Result: %.2f K\n", convertedTemp);
                        break;
                    case 6:
                        convertedTemp = kelvinToFahrenheit(inputTemp);
                        System.out.printf("Result: %.2f °F\n", convertedTemp);
                        break;
                }
            } else if (choice != 7) {
                System.out.println("Invalid choice. Please enter a number from 1 to 7.");
            }

        } while (choice != 7);

        System.out.println("Program exited.");
        sc.close();
    }
}
