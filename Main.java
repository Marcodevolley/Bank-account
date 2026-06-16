import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("Enter Name: ");
            String Name = scanner.nextLine();

            ArrayList<String> classes = new ArrayList<>();
            ArrayList<String> lettergrades = new ArrayList<>();

            System.out.println(Name + ", Please input your classes and their letter grade: ");
            String ClassnameAndGrades = scanner.nextLine();
            String[] parts = ClassnameAndGrades.split(" ");

            for (int i = 0; i < parts.length; i++) {
                if (i % 2 == 0) {
                    classes.add(parts[i]);
                } else {
                    lettergrades.add(parts[i]);
                }
            }

            Student student = new Student(Name, classes, lettergrades);

            GradeCalc gradeCalc = new GradeCalc(lettergrades);

            System.out.println("Your GPA is" + gradeCalc.GPA());

    }
}