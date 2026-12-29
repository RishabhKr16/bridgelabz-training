import java.util.Arrays;

public class NumberCheckerDigits {
    static int countDigits(int n) {
        n = Math.abs(n);
        if (n == 0) return 1;
        int count = 0;
        while (n > 0) { count++; n /= 10; }
        return count;
    }
    static int[] digits(int n) {
        n = Math.abs(n);
        int[] d = new int[countDigits(n)];
        for (int i = d.length - 1; i >= 0; i--) { d[i] = n % 10; n /= 10; }
        return d;
    }
    static boolean isDuck(int[] d) {
        for (int x : d) if (x == 0) return true;
        return false;
    }
    static boolean isArmstrong(int n, int[] d) {
        int sum = 0;
        for (int x : d) sum += (int)Math.pow(x, d.length);
        return Math.abs(n) == sum;
    }
    static int[] largestTwo(int[] d) {
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int x : d) {
            if (x > first) { second = first; first = x; }
            else if (x > second) second = x;
        }
        return new int[]{first, second};
    }
    static int[] smallestTwo(int[] d) {
        int first = Integer.MAX_VALUE, second = Integer.MAX_VALUE;
        for (int x : d) {
            if (x < first) { second = first; first = x; }
            else if (x < second) second = x;
        }
        return new int[]{first, second};
    }
    public static void main(String[] args) {
        int n = 153;
        int[] d = digits(n);
        System.out.println("Digits: " + Arrays.toString(d));
        System.out.println("Count: " + countDigits(n));
        System.out.println("Duck: " + isDuck(d));
        System.out.println("Armstrong: " + isArmstrong(n, d));
        System.out.println("Largest two: " + Arrays.toString(largestTwo(d)));
        System.out.println("Smallest two: " + Arrays.toString(smallestTwo(d)));
    }
}