import java.util.Scanner;

public class CollinearPoints {
    static double slope(double x1, double y1, double x2, double y2) {
        if (x2 == x1) return Double.POSITIVE_INFINITY;
        return (y2 - y1) / (x2 - x1);
    }
    static boolean collinearBySlope(double x1, double y1, double x2, double y2, double x3, double y3) {
        return (x2 - x1) * (y3 - y1) == (y2 - y1) * (x3 - x1);
    }
    static double triangleArea(double x1, double y1, double x2, double y2, double x3, double y3) {
        return Math.abs(0.5 * (x1*(y2-y3) + x2*(y3-y1) + x3*(y1-y2)));
    }
    static boolean collinearByArea(double x1, double y1, double x2, double y2, double x3, double y3) {
        return triangleArea(x1,y1,x2,y2,x3,y3) == 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x1 y1 x2 y2 x3 y3: ");
        double x1=sc.nextDouble(), y1=sc.nextDouble(), x2=sc.nextDouble(), y2=sc.nextDouble(), x3=sc.nextDouble(), y3=sc.nextDouble();
        System.out.println("Slope AB: " + slope(x1,y1,x2,y2));
        System.out.println("Slope BC: " + slope(x2,y2,x3,y3));
        System.out.println("Collinear (slope/cross-product): " + collinearBySlope(x1,y1,x2,y2,x3,y3));
        System.out.println("Area: " + triangleArea(x1,y1,x2,y2,x3,y3));
        System.out.println("Collinear (area): " + collinearByArea(x1,y1,x2,y2,x3,y3));
        sc.close();
    }
}