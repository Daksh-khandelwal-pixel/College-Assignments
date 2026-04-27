package Expreiments.Exp6;

public class Matrix_Mul {
    public static void main(String[] args) {
           int[][] A = {{1, 2}, {3, 4}};
    int[][] B = {{40,56},{4,7}};
    int n = A.length;
    int[][] C = new int[n][n];

    // row of A × col of B
    for (int i = 0; i < n; i++)
        for (int j = 0; j < n; j++)
            for (int k = 0; k < n; k++)
                C[i][j] += A[i][k] * B[k][j];

    
    for (int i = 0; i < n; i++) {
        System.out.print("| "); // Start of row
        for (int j = 0; j < n; j++) {
            System.out.printf("%4d ", C[i][j]); // Aligned spacing
        }
        System.out.println(" |"); // End of row
    }
    
    }
}
