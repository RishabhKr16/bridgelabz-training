import java.util.Arrays;

public class UniqueOTPGenerator {
    static int generateOTP() { return 100000 + (int)(Math.random() * 900000); }
    static boolean isUnique(int[] a) {
        for (int i = 0; i < a.length; i++)
            for (int j = i + 1; j < a.length; j++)
                if (a[i] == a[j]) return false;
        return true;
    }
    public static void main(String[] args) {
        int[] otps = new int[10];
        for (int i = 0; i < otps.length; i++) otps[i] = generateOTP();
        System.out.println("OTPs: " + Arrays.toString(otps));
        System.out.println("All unique: " + isUnique(otps));
    }
}