import java.util.Scanner;

public class StudentGradeManager {
    private static final int MAX_STUDENTS = 100;
    private static final int SUBJECT_COUNT = 5;

    private String[] names = new String[MAX_STUDENTS];
    private double[][] marks = new double[MAX_STUDENTS][SUBJECT_COUNT];
    private int count = 0;

    private Scanner scanner = new Scanner(System.in);

    public void start() {
        boolean run = true;
        while (run) {
            System.out.println("\n1.Add Student 2.View Students 3.Report 4.Exit");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> generateReport();
                case 4 -> run = false;
            }
        }
    }

    private void addStudent() {
        System.out.print("Name: ");
        names[count] = scanner.nextLine();
        for (int i = 0; i < SUBJECT_COUNT; i++) {
            marks[count][i] = scanner.nextDouble();
        }
        scanner.nextLine();
        count++;
    }

    private void viewStudents() {
        for (int i = 0; i < count; i++) {
            double avg = GradeCalculator.average(marks[i]);
            System.out.println(names[i] + " Avg: " + avg + " Grade: " + GradeCalculator.grade(avg));
        }
    }

    private void generateReport() {
        ReportGenerator.generate(names, marks, count);
    }
}
