import java.util.Arrays;

public class FootballTeamHeights {
    static int[] createHeights() {
        int[] heights = new int[11];
        for (int i = 0; i < heights.length; i++) heights[i] = 150 + (int)(Math.random() * 101);
        return heights;
    }
    static int sum(int[] a) {
        int total = 0;
        for (int n : a) total += n;
        return total;
    }
    static double mean(int[] a) { return (double) sum(a) / a.length; }
    static int shortest(int[] a) {
        int min = Integer.MAX_VALUE;
        for (int n : a) if (n < min) min = n;
        return min;
    }
    static int tallest(int[] a) {
        int max = Integer.MIN_VALUE;
        for (int n : a) if (n > max) max = n;
        return max;
    }
    public static void main(String[] args) {
        int[] heights = createHeights();
        System.out.println("Heights: " + Arrays.toString(heights));
        System.out.println("Sum: " + sum(heights));
        System.out.println("Mean: " + mean(heights));
        System.out.println("Shortest: " + shortest(heights) + " cm");
        System.out.println("Tallest: " + tallest(heights) + " cm");
    }
}