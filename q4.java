import java.util.Scanner;

public class StudentGradeEvaluator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter student marks (0-100): ");
        int marks = scanner.nextInt();
        
        String grade = evaluateGrade(marks);
        System.out.println(grade);
        
        scanner.close();
    }

    public static String evaluateGrade(int marks) {
        if (marks >= 85) {
            return "A Grade";
        } else if (marks >= 70) {
            return "B Grade";
        } else if (marks >= 50) {
            return "C Grade";
        } else {
            return "Fail";
        }
    }
}