package Lab_5;

import java.util.Arrays;

public class Vogels_Approch {
    static final int INF = 1000;
    public static int solveTransportationProblemUsingVAM(int[][] costs, int[] supply, int[] demand){
        int n = costs.length; // Number of rows or number of supply
        int m = costs[0].length; //Number of columns or number of demand
        
        // Create a copy of costs, supply, and demand to modify during allocation
        int[][] currentCosts = new int[n][m];
        for (int i = 0; i < n; i++) {
            System.arraycopy(costs[i], 0, currentCosts[i], 0, m);
        }
        int[] currentSupply = Arrays.copyOf(supply, n); 
        int[] currentDemand = Arrays.copyOf(demand, m); 

        int totalCost = 0;

        // Continue until all supply and demand are met
        while (Arrays.stream(currentSupply).sum() > 0 && Arrays.stream(currentDemand).sum() > 0) {
            // Calculate row penalties
            int[] rowPenalties = calculatePenalties(currentCosts, n, m, true);
            // Calculate column penalties
            int[] colPenalties = calculatePenalties(currentCosts, n, m, false);

            int maxPenaltyRowIndex = -1;
            int maxPenaltyColIndex = -1;
            int maxPenaltyValue = -1;

            // Find the row with the maximum penalty
            for (int i = 0; i < n; i++) {
                if (rowPenalties[i] > maxPenaltyValue) {
                    maxPenaltyValue = rowPenalties[i];
                    maxPenaltyRowIndex = i;
                    maxPenaltyColIndex = -1; // Reset column index
                }
            }
            // Find the column with the maximum penalty
            for (int j = 0; j < m; j++) {
                if (colPenalties[j] > maxPenaltyValue) {
                    maxPenaltyValue = colPenalties[j];
                    maxPenaltyColIndex = j;
                    maxPenaltyRowIndex = -1; // Reset row index
                }
            }

            int allocateRow = 0;
            int allocateCol = 0;

            if (maxPenaltyRowIndex != -1) { // Maximum penalty is in a row
                int minCostInRow = INF;
                for (int j = 0; j < m; j++) {
                    if (currentCosts[maxPenaltyRowIndex][j] < minCostInRow) {
                        minCostInRow = currentCosts[maxPenaltyRowIndex][j];
                        allocateCol = j;
                    }
                }
                allocateRow = maxPenaltyRowIndex;
            } else { // Maximum penalty is in a column
                int minCostInCol = INF;
                for (int i = 0; i < n; i++) {
                    if (currentCosts[i][maxPenaltyColIndex] < minCostInCol) {
                        minCostInCol = currentCosts[i][maxPenaltyColIndex];
                        allocateRow = i;
                    }
                }
                allocateCol = maxPenaltyColIndex;
            }

            // Perform allocation
            int allocationAmount = Math.min(currentSupply[allocateRow], currentDemand[allocateCol]);
            totalCost += allocationAmount * currentCosts[allocateRow][allocateCol];

            currentSupply[allocateRow] -= allocationAmount;
            currentDemand[allocateCol] -= allocationAmount;

            // Mark exhausted row/column as unavailable
            if (currentSupply[allocateRow] == 0) {
                for (int j = 0; j < m; j++) {
                    currentCosts[allocateRow][j] = INF; // Mark row as exhausted
                }
            }
            if (currentDemand[allocateCol] == 0) {
                for (int i = 0; i < n; i++) {
                    currentCosts[i][allocateCol] = INF; // Mark column as exhausted
                }
            }
        }
        return totalCost;
    }
    // Method to calculate penalties for rows or columns
    public static int[] calculatePenalties(int[][] costs, int numRows, int numCols, boolean isRow) {
        int[] penalties = new int[isRow ? numRows : numCols];
        for (int i = 0; i < (isRow ? numRows : numCols); i++) {
            int smallest = INF;
            int secondSmallest = INF;

            for (int j = 0; j < (isRow ? numCols : numRows); j++) {
                int cost = isRow ? costs[i][j] : costs[j][i];
                if (cost < INF) {
                    if (cost < smallest) {
                        secondSmallest = smallest;
                        smallest = cost;
                    } else if (cost < secondSmallest) {
                        secondSmallest = cost;
                    }
                }
            }
            if (secondSmallest < INF) {
                penalties[i] = secondSmallest - smallest;
            } else {
                penalties[i] = 0; // Or handle cases with only one available cost
            }
        }
        return penalties;
    }
    public static void main(String[] args) {
        int[][] costs = {
            {12, 10, 12, 13},
            {7, 11, 8, 14},
            {6, 16, 11, 7}
        };
        int[] supply = {500, 300, 200};
        int[] demand = {180, 150, 350, 320}; // Example with 4 destinations

        // Ensure the problem is balanced (total supply equals total demand)
        int totalSupply = Arrays.stream(supply).sum();
        int totalDemand = Arrays.stream(demand).sum();

        if (totalSupply != totalDemand) {
            System.out.println("The transportation problem is unbalanced. Please adjust supply or demand.");
            return;
        }

        System.out.println("\nAllocation Matrix:");
        for (int i = 0; i < supply.length; i++) {
            for (int j = 0; j < demand.length; j++) {
                System.out.print(costs[i][j] + "\t");
            }
            System.out.println();
        }

        int minCost = solveTransportationProblemUsingVAM(costs, supply, demand);
        System.out.println("Minimum transportation cost using VAM: " + minCost);
        
    }
}
