package Lab_3;
import java.util.*;
public class North_West_Approch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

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

        int i=0,j=0;
        while(i<n && j<m){
            if(supply[i] == 0){
                i++;
                continue;
            }
            if(demand[j] == 0){
                j++;
                continue;
            }
            int allocationAmount = Math.min(supply[i], demand[j]);
            allocations[i][j] = allocationAmount;
            supply[i] -= allocationAmount;
            demand[j] -= allocationAmount;
        }
        System.out.println("Allocation matrix");
        for(int x=0;x<n;x++){
            for(int y=0;y<m;y++){
                System.out.print(allocations[x][y] + "\t");
            }
            System.out.println();
        }
        System.out.println("Total Cost :");
        int totalCost = 0;
        for(int x=0;x<n;x++){
            for(int y=0;y<m;y++){
                totalCost += allocations[x][y] * cost[x][y];
            }
        }
        System.out.println(totalCost);
        sc.close();
    } 
}