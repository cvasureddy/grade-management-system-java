public class GradeCalculator {

    public static double average(double[] m) {
        double sum = 0;
        for (double v : m) sum += v;
        return sum / m.length;
    }

    public static String grade(double avg) {
        if (avg >= 90) return "A+";
        if (avg >= 80) return "A";
        if (avg >= 70) return "B";
        if (avg >= 60) return "C";
        if (avg >= 50) return "D";
        return "F";
    }
}
