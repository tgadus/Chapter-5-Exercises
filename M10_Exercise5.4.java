public class MilesToKilometers {
    public static void main(String[] args) {
        final double MILES_TO_KILOMETERS = 1.609;

        // Table header
        System.out.printf("%-10s%-10s%n", "Miles", "Kilometers");
        System.out.println("----------------------");

        // Generate rows
        for (int miles = 1; miles <= 10; miles++) {
            double kilometers = miles * MILES_TO_KILOMETERS;
            System.out.printf("%-10d%-10.3f%n", miles, kilometers);
        }
    }
}