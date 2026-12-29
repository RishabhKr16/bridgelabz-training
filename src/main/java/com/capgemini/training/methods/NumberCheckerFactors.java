public class NumberCheckerFactors {
    static int[] factors(int n) {
        if (n <= 0) return new int[0];
        int count = 0; for (int i = 1; i <= n; i++) if (n % i == 0) count++;
        int[] a = new int[count]; int k = 0;
        for (int i = 1; i <= n; i++) if (n % i == 0) a[k++] = i;
        return a;
    }
    static int greatestFactor(int[] a) { return a.length == 0 ? 0 : a[a.length - 1]; }
    static long sum(int[] a) { long s = 0; for (int x : a) s += x; return s; }
    static long product(int[] a) { long p = 1; for (int x : a) p *= x; return p; }
    static double productCubes(int[] a) { double p = 1; for (int x : a) p *= Math.pow(x, 3); return p; }
    static long properSum(int[] a) { long s = 0; for (int x : a) if (x != (a.length == 0 ? 0 : a[a.length - 1])) s += x; return s; }
    static boolean isPerfect(int n, int[] a) { return n > 0 && properSum(a) == n; }
    static boolean isAbundant(int n, int[] a) { return n > 0 && properSum(a) > n; }
    static boolean isDeficient(int n, int[] a) { return n > 0 && properSum(a) < n; }
    static int factorial(int n) { int f = 1; for (int i = 2; i <= n; i++) f *= i; return f; }
    static boolean isStrong(int n) {
        int x = n, s = 0; if (x == 0) return false;
        while (x > 0) { s += factorial(x % 10); x /= 10; }
        return s == n;
    }
    public static void main(String[] args) {
        int n = 28; int[] a = factors(n);
        System.out.println("Factors: " + java.util.Arrays.toString(a));
        System.out.println("Greatest: " + greatestFactor(a));
        System.out.println("Sum: " + sum(a));
        System.out.println("Product: " + product(a));
        System.out.println("Product of cubes: " + productCubes(a));
        System.out.println("Perfect: " + isPerfect(n, a));
        System.out.println("Abundant: " + isAbundant(n, a));
        System.out.println("Deficient: " + isDeficient(n, a));
        System.out.println("Strong: " + isStrong(n));
    }
}