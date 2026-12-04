import java.util.Scanner;
import academic.grading.GradeCalculator;

public class MainApp {
    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);

        System.out.println("Enter no. of subjects: ");
        int totalSubjects = scn.nextInt();

        System.out.println("Enter subject marks:");

        double[] studentMarks = new double[totalSubjects];

        for (int i = 0; i < totalSubjects; i++) {
            studentMarks[i] = scn.nextDouble();
        }

        double totalMarks = GradeCalculator.calculateTotal(studentMarks);

        double percentage = GradeCalculator.calculatePercentage(
            totalMarks, totalSubjects);

        String finalGrade = GradeCalculator.determineGrade(percentage);

        System.out.println("========================================");
        System.out.println("      STUDENT REPORT CARD");
        System.out.println("========================================");
        System.out.println("Number of Subjects : " + totalSubjects);
        System.out.println("Total Marks Earned : " + totalMarks + " / " + (totalSubjects * 100));
        System.out.printf("Final Percentage : %.2f%%\n", percentage);
        System.out.println("Final Grade : " + finalGrade);
        System.out.println("========================================");

        scn.close();
    }
}