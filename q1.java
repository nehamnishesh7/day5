import java.util.Scanner;

public class ShoppingDiscountSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter Bill Amount: ");
        double originalBill = scanner.nextDouble();
        
        System.out.print("Enter Discount Percentage: ");
        double discountPercentage = scanner.nextDouble();
        
        double finalBill = calculateFinalBill(originalBill, discountPercentage);
        
        System.out.println("Bill Amount: " + originalBill);
        System.out.println("Discount: " + discountPercentage + "%");
        System.out.println("Final Bill: " + finalBill);
        
        scanner.close();
    }

    public static double calculateFinalBill(double billAmount, double discountPercent) {
        double discountAmount = billAmount * (discountPercent / 100);
        return billAmount - discountAmount;
    }
}