import java.util.Scanner;

public class TravelExpenseCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter travel distance (in km): ");
        double distance = scanner.nextDouble();
        
        System.out.print("Enter mileage (km per litre): ");
        double mileage = scanner.nextDouble();
        
        System.out.print("Enter petrol price per litre: ");
        double petrolPrice = scanner.nextDouble();
        
        double totalCost = calculateTravelCost(distance, mileage, petrolPrice);
        
        System.out.println("Estimated Travel Cost: " + totalCost);
        
        scanner.close();
    }

    public static double calculateTravelCost(double distance, double mileage, double petrolPrice) {
        double petrolNeeded = distance / mileage;
        return petrolNeeded * petrolPrice;
    }
}