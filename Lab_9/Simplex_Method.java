//1x + 2y ≤ 6  
//3x + 2y ≤ 12  
//x, y ≥ 0

public class Simplex_Method {

    private static final int MAX_ROWS = 3; // Constraints + 1 for Z row
    private static final int MAX_COLS = 5; // x, y, s1, s2, RHS

    private static double[][] tableau = new double[MAX_ROWS][MAX_COLS];

    public static void main(String[] args) {

        // Step 1: Initialize Tableau
        // Constraint 1: x + 2y + s1 = 6
        tableau[0] = new double[] { 1, 2, 1, 0, 6 };

        // Constraint 2: 3x + 2y + s2 = 12
        tableau[1] = new double[] { 3, 2, 0, 1, 12 };

        // Objective Function: Z = 3x + 5y => -3x -5y + 0 + 0 + 0
        tableau[2] = new double[] { -3, -5, 0, 0, 0 };

        solveSimplex();

        printResult();
    }

    // Step 2: Simplex Algorithm Loop
    private static void solveSimplex() {
        while (true) {
            int pivotCol = findPivotColumn();
            if (pivotCol == -1)
                break; // No negative coefficients => optimal

            int pivotRow = findPivotRow(pivotCol);
            if (pivotRow == -1) {
                System.out.println("Unbounded solution.");
                return;
            }

            pivot(pivotRow, pivotCol);
        }
    }

    // Step 3: Find the entering variable (most negative in Z row)
    private static int findPivotColumn() {
        int pivotCol = -1;
        double min = 0;
        for (int j = 0; j < MAX_COLS - 1; j++) {
            if (tableau[MAX_ROWS - 1][j] < min) {
                min = tableau[MAX_ROWS - 1][j];
                pivotCol = j;
            }
        }
        return pivotCol;
    }

    // Step 4: Find the leaving variable (min ratio test)
    private static int findPivotRow(int pivotCol) {
        int pivotRow = -1;
        double minRatio = Double.MAX_VALUE;
        for (int i = 0; i < MAX_ROWS - 1; i++) {
            double value = tableau[i][pivotCol];
            if (value > 0) {
                double ratio = tableau[i][MAX_COLS - 1] / value;
                if (ratio < minRatio) {
                    minRatio = ratio;
                    pivotRow = i;
                }
            }
        }
        return pivotRow;
    }

    // Step 5: Pivot operation
    private static void pivot(int pivotRow, int pivotCol) {
        double pivotElement = tableau[pivotRow][pivotCol];

        // Make pivot element 1
        for (int j = 0; j < MAX_COLS; j++) {
            tableau[pivotRow][j] /= pivotElement;
        }

        // Make other rows' pivotCol = 0
        for (int i = 0; i < MAX_ROWS; i++) {
            if (i != pivotRow) {
                double factor = tableau[i][pivotCol];
                for (int j = 0; j < MAX_COLS; j++) {
                    tableau[i][j] -= factor * tableau[pivotRow][j];
                }
            }
        }
    }

    // Step 6: Print Result
    private static void printResult() {
        System.out.println("\nOptimal solution found:");
        System.out.println("x = " + tableau[0][MAX_COLS - 1]);
        System.out.println("y = " + tableau[1][MAX_COLS - 1]);
        System.out.println("Maximum Z = " + tableau[2][MAX_COLS - 1]);
    }
}
