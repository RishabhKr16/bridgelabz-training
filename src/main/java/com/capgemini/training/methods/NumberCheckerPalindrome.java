import java.util.Arrays;

public class NumberCheckerPalindrome {
    static int countDigits(int n) {
        n = Math.abs(n); if (n == 0) return 1;
        int c = 0; while (n > 0) { c++; n /= 10; } return c;
    }
    static int[] digits(int n) {
        n = Math.abs(n); int[] d = new int[countDigits(n)];
        for (int i = d.length - 1; i >= 0; i--) { d[i] = n % 10; n /= 10; }
        return d;
    }
    static int[] reverse(int[] a) {
        int[] r = new int[a.length];
        for (int i = 0; i < a.length; i++) r[i] = a[a.length - 1 - i];
        return r;
    }
    static boolean arraysEqual(int[] a, int[] b) { return Arrays.equals(a, b); }
    static boolean isPalindrome(int n, int[] d) { return arraysEqual(d, reverse(d)); }
    static boolean isDuck(int[] d) { for (int x : d) if (x == 0) return true; return false; }
    public static void main(String[] args) {
        int n = 1221; int[] d = digits(n);
        System.out.println("Digits: " + Arrays.toString(d));
        System.out.println("Reversed: " + Arrays.toString(reverse(d)));
        System.out.println("Palindrome: " + isPalindrome(n, d));
        System.out.println("Duck: " + isDuck(d));
    }
}