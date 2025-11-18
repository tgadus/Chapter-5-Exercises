public class ConversionTables {
    public static void main(String[] args) {
        final double MILES_TO_KILOMETERS = 1.609;
        final double KILOMETERS_TO_MILES = 1 / MILES_TO_KILOMETERS;

        // Table headers
        System.out.printf("%-7s%-12s | %-12s%-7s%n", "Miles", "Kilometers", "Kilometers", "Miles");
        System.out.println("-----------------------------------------------");

        // Generate rows
        for (int i = 1; i <= 10; i++) {
            int miles = i;
            double kilometersFromMiles = miles * MILES_TO_KILOMETERS;

            int kilometers = 20 + (i - 1) * 5;
            double milesFromKilometers = kilometers * KILOMETERS_TO_MILES;

            System.out.printf("%-7d%-12.3f | %-12d%-7.3f%n",
                    miles, kilometersFromMiles, kilometers, milesFromKilometers);
        }
    }
}