import java.util.Scanner;

public class EuclideanDistanceAndLine {
    static double distance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }
    static double[] line(double x1, double y1, double x2, double y2) {
        if (x2 == x1) return new double[]{Double.POSITIVE_INFINITY, x1};
        double m = (y2 - y1) / (x2 - x1);
        return new double[]{m, y1 - m * x1};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x1 y1 x2 y2: ");
        double x1 = sc.nextDouble(), y1 = sc.nextDouble(), x2 = sc.nextDouble(), y2 = sc.nextDouble();
        double[] equation = line(x1, y1, x2, y2);
        System.out.println("Distance: " + distance(x1, y1, x2, y2));
        if (Double.isInfinite(equation[0])) System.out.println("Line: x = " + equation[1]);
        else System.out.println("Line: y = " + equation[0] + "x + " + equation[1]);
        sc.close();
    }
}