import java.util.Arrays;

public class NumberCheckerDigitSums {
    static int countDigits(int n) {
        n = Math.abs(n);
        if (n == 0) return 1;
        int c = 0; while (n > 0) { c++; n /= 10; } return c;
    }
    static int[] digits(int n) {
        n = Math.abs(n); int[] d = new int[countDigits(n)];
        for (int i = d.length - 1; i >= 0; i--) { d[i] = n % 10; n /= 10; }
        return d;
    }
    static int sumDigits(int[] d) { int s = 0; for (int x : d) s += x; return s; }
    static int sumSquares(int[] d) { int s = 0; for (int x : d) s += (int)Math.pow(x, 2); return s; }
    static boolean isHarshad(int n, int[] d) { int s = sumDigits(d); return n > 0 && s != 0 && n % s == 0; }
    static int[][] frequency(int[] d) {
        int[][] f = new int[10][2];
        for (int i = 0; i < 10; i++) f[i][0] = i;
        for (int x : d) f[x][1]++;
        return f;
    }
    public static void main(String[] args) {
        int n = 21; int[] d = digits(n);
        System.out.println("Digits: " + Arrays.toString(d));
        System.out.println("Sum: " + sumDigits(d));
        System.out.println("Sum of squares: " + sumSquares(d));
        System.out.println("Harshad: " + isHarshad(n, d));
        System.out.println("Digit frequency (digit, frequency):");
        for (int[] row : frequency(d)) if (row[1] > 0) System.out.println(Arrays.toString(row));
    }
}