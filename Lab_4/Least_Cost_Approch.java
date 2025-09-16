package Lab_4;

import java.util.Scanner;

public class Least_Cost_Approch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Dynamic Data
        // System.out.println("Enter no of rows and columns");
        // int n = sc.nextInt();
        // int m = sc.nextInt();
        // int[][] cost = new int[n][m];
        // System.out.println("Enter the cost metrix");
        // for(int i=0;i<n;i++){
        //     for(int j=0;j<m;j++){
        //         cost[i][j] = sc.nextInt();
        //     }
        // }
        // int[] supply = new int[n];
        // int[] demand = new int[m];
        // System.out.println("Enter supply for each row");
        // for(int i=0;i<n;i++){
        //     supply[i] = sc.nextInt();
        // }
        // System.out.println("Enter demand for each row");
        // for(int i=0;i<m;i++){
        //     demand[i] = sc.nextInt();
        // }

        //Static data
        int n = 3;
        int m = 4;

        int[][] cost = {
                { 12, 10, 12, 13 },
                { 7, 11, 8, 14 },
                { 6, 16, 11, 7 }
        };

        int[] supply = { 500, 300, 200 };
        int[] demand = { 180, 150, 350, 320 };

        int[][] allocations = new int[n][m];
        int totalSupply = 0;
        int totalDemand = 0;
        for(int i=0;i<n;i++){
            totalSupply += supply[i];
        }
        for(int i=0;i<m;i++){
            totalDemand += demand[i];
        }
        if(totalSupply != totalDemand){
            System.out.println("Supply and Demand shoud be same.");
            return;
        }
        while (true) { 
            int minCost = Integer.MAX_VALUE;
            int minRow = -1, minCol = -1;

            //Find the cell with the min cost
            for(int i=0;i<n;i++){
                if(supply[i] == 0){
                    continue;
                }
                for (int j = 0; j < m; j++) {
                    if(demand[j] == 0){
                        continue;
                    }
                    if(cost[i][j] < minCost){
                        minCost = cost[i][j];
                        minRow = i;
                        minCol = j;
                    }   
                }
            }

            //All allocation Done
            if(minRow == -1 || minCol == -1)
                break;
            
            int allocationAmount = Math.min(supply[minRow],demand[minCol]);
            allocations[minRow][minCol] = allocationAmount;
            supply[minRow] -= allocationAmount;
            demand[minCol] -= allocationAmount;
        }
        System.out.println("\nAllocation Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(allocations[i][j] + "\t");
            }
            System.out.println();
        }

        int totalCost = 0;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                totalCost += allocations[i][j] * cost[i][j];

        System.out.println("\nTotal Transportation Cost: " + totalCost);
        System.out.println();
        System.out.println("Least Cost Matrix is completed!");
        System.out.println();

        sc.close();
    }
}
