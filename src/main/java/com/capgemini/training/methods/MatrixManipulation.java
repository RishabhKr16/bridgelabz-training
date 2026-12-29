import java.util.Arrays;

public class MatrixManipulation {
    static int[][] randomMatrix(int rows, int cols) {
        int[][] a = new int[rows][cols];
        for (int i=0; i<rows; i++) for (int j=0; j<cols; j++) a[i][j] = (int)(Math.random()*10);
        return a;
    }
    static int[][] add(int[][] a, int[][] b) {
        if (a.length != b.length || a[0].length != b[0].length) throw new IllegalArgumentException("Dimensions must match.");
        int[][] c = new int[a.length][a[0].length];
        for (int i=0; i<a.length; i++) for (int j=0; j<a[0].length; j++) c[i][j] = a[i][j] + b[i][j];
        return c;
    }
    static int[][] subtract(int[][] a, int[][] b) {
        if (a.length != b.length || a[0].length != b[0].length) throw new IllegalArgumentException("Dimensions must match.");
        int[][] c = new int[a.length][a[0].length];
        for (int i=0; i<a.length; i++) for (int j=0; j<a[0].length; j++) c[i][j] = a[i][j] - b[i][j];
        return c;
    }
    static int[][] multiply(int[][] a, int[][] b) {
        if (a[0].length != b.length) throw new IllegalArgumentException("Incompatible dimensions.");
        int[][] c = new int[a.length][b[0].length];
        for (int i=0; i<a.length; i++) for (int j=0; j<b[0].length; j++)
            for (int k=0; k<b.length; k++) c[i][j] += a[i][k] * b[k][j];
        return c;
    }
    static int[][] transpose(int[][] a) {
        int[][] t = new int[a[0].length][a.length];
        for (int i=0; i<a.length; i++) for (int j=0; j<a[0].length; j++) t[j][i] = a[i][j];
        return t;
    }
    static int determinant2(int[][] a) {
        if (a.length != 2 || a[0].length != 2) throw new IllegalArgumentException("Need 2x2.");
        return a[0][0]*a[1][1] - a[0][1]*a[1][0];
    }
    static int determinant3(int[][] a) {
        if (a.length != 3 || a[0].length != 3) throw new IllegalArgumentException("Need 3x3.");
        return a[0][0]*(a[1][1]*a[2][2]-a[1][2]*a[2][1])
             - a[0][1]*(a[1][0]*a[2][2]-a[1][2]*a[2][0])
             + a[0][2]*(a[1][0]*a[2][1]-a[1][1]*a[2][0]);
    }
    static double[][] inverse2(int[][] a) {
        int det = determinant2(a); if (det == 0) return null;
        return new double[][]{{a[1][1]/(double)det, -a[0][1]/(double)det}, {-a[1][0]/(double)det, a[0][0]/(double)det}};
    }
    static double[][] inverse3(int[][] a) {
        int det = determinant3(a); if (det == 0) return null;
        double[][] c = new double[3][3];
        c[0][0]=(a[1][1]*a[2][2]-a[1][2]*a[2][1])/(double)det;
        c[0][1]=(a[0][2]*a[2][1]-a[0][1]*a[2][2])/(double)det;
        c[0][2]=(a[0][1]*a[1][2]-a[0][2]*a[1][1])/(double)det;
        c[1][0]=(a[1][2]*a[2][0]-a[1][0]*a[2][2])/(double)det;
        c[1][1]=(a[0][0]*a[2][2]-a[0][2]*a[2][0])/(double)det;
        c[1][2]=(a[0][2]*a[1][0]-a[0][0]*a[1][2])/(double)det;
        c[2][0]=(a[1][0]*a[2][1]-a[1][1]*a[2][0])/(double)det;
        c[2][1]=(a[0][1]*a[2][0]-a[0][0]*a[2][1])/(double)det;
        c[2][2]=(a[0][0]*a[1][1]-a[0][1]*a[1][0])/(double)det;
        return c;
    }
    static void display(int[][] a) { for (int[] row : a) System.out.println(Arrays.toString(row)); }
    static void display(double[][] a) { if (a == null) { System.out.println("Inverse does not exist (determinant is zero)."); return; } for (double[] row : a) System.out.println(Arrays.toString(row)); }
    public static void main(String[] args) {
        int[][] a = randomMatrix(3,3), b = randomMatrix(3,3);
        System.out.println("Matrix A:"); display(a);
        System.out.println("Matrix B:"); display(b);
        System.out.println("A + B:"); display(add(a,b));
        System.out.println("A - B:"); display(subtract(a,b));
        System.out.println("A * B:"); display(multiply(a,b));
        System.out.println("Transpose A:"); display(transpose(a));
        System.out.println("Determinant A: " + determinant3(a));
        System.out.println("Inverse A:"); display(inverse3(a));
        int[][] small = randomMatrix(2,2);
        System.out.println("Random 2x2:"); display(small);
        System.out.println("Determinant 2x2: " + determinant2(small));
        System.out.println("Inverse 2x2:"); display(inverse2(small));
    }
}