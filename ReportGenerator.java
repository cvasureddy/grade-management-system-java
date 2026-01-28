public class ReportGenerator {

    public static void generate(String[] names, double[][] marks, int count) {
        System.out.println("\n--- Report ---");
        for (int i = 0; i < count; i++) {
            double avg = GradeCalculator.average(marks[i]);
            System.out.println(names[i] + " : " + avg);
        }
    }
}
