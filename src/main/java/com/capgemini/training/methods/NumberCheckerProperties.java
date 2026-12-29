public class NumberCheckerProperties {
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) if (n % i == 0) return false;
        return true;
    }
    static int digitSum(long n) { int s = 0; while (n > 0) { s += n % 10; n /= 10; } return s; }
    static boolean isNeon(int n) { return digitSum((long)n * n) == n; }
    static boolean isSpy(int n) {
        int sum = 0, product = 1, x = n;
        if (x == 0) return true;
        while (x > 0) { int d = x % 10; sum += d; product *= d; x /= 10; }
        return sum == product;
    }
    static boolean isAutomorphic(int n) {
        long square = (long)n * n; long divisor = 1;
        for (int x = n; x > 0; x /= 10) divisor *= 10;
        return square % divisor == n;
    }
    static boolean isBuzz(int n) { return n % 7 == 0 || n % 10 == 7; }
    public static void main(String[] args) {
        int n = 7;
        System.out.println("Prime: " + isPrime(n));
        System.out.println("Neon: " + isNeon(n));
        System.out.println("Spy: " + isSpy(n));
        System.out.println("Automorphic: " + isAutomorphic(n));
        System.out.println("Buzz: " + isBuzz(n));
    }
}