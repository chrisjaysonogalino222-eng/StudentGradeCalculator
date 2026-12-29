import java.util.Scanner;

import javax.swing.UIDefaults.ActiveValue;

class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("     STUDENT GRADE CALCULATOR    ");
        System.out.println("=================================");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Mathematic Grade: ");
        int mathGrade = sc.nextInt();

        System.out.print("Enter Science Grade: ");
        int sciGrade = sc.nextInt();

        System.out.print("Enter Programming Grade: ");
        int progGrade = sc.nextInt();

        System.out.println("=================================");
        System.out.println("         STUDENT REPORT          ");
        System.out.println("=================================");

        System.out.println("Student Name: " + name);
        System.out.println("Mathematics " + mathGrade);
        System.out.println("Science: " + sciGrade);
        System.out.println("Programming: " + progGrade);

        int allSub = mathGrade + sciGrade + progGrade;
        double ave = allSub / 3;
        System.out.println(ave);
        if (ave >= 75) {
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED");
        }
    }

}