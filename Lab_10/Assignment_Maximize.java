// package Lab_10;

public class Assignment_Maximize {
    public static void findRelativeLoseMatrix(int[][] newcost, int[][] originalCost){
        int n = newcost.length;
        int max = newcost[1][1];

        for (int i = 0; i < n; i++) {
            for(int j=0;j<n;j++){
                if(newcost[i][j] > max){
                    max = newcost[i][j];
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for(int j=0;j<n;j++){
                newcost[i][j] = max - newcost[i][j];
            }
        }
        rowReduction(newcost,originalCost);

    }

    public static void rowReduction(int[][] cost,int[][] originalCost){
        int n = cost.length;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            for(int j=0;j<n;j++){
                if(cost[i][j] < min){
                    min = cost[i][j];
                }
            }
            for(int k=0;k<n;k++){
                cost[i][k] = cost[i][k] - min;
            }
            min = Integer.MAX_VALUE;
        }
        colReduction(cost, originalCost);
    }
    
    public static void colReduction(int[][] cost, int[][] originalCost){
        int n = cost.length;
        int min = Integer.MAX_VALUE;

        for(int j=0;j<n;j++){
            min = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                if(cost[i][j] < min){
                    min = cost[i][j];
                }
            }
            for(int k=0;k<n;k++){
                cost[k][j] = cost[k][j] - min;
            }
        }

        // for (int i = 0; i < n; i++) {
        //     for(int j=0;j<n;j++){
        //         System.out.print(cost[i][j]+"\t");
        //     }
        //     System.out.println();
        // }
        assignment(cost, originalCost);
    }
 
    public static void assignment(int[][] cost, int[][] originalCost){
        int n = cost.length;
        // assignment
        boolean[] rowAssigned = new boolean[n];
        boolean[] colAssigned = new boolean[n];
        int totalCost = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (cost[i][j] == 0 && !rowAssigned[i] && !colAssigned[j]) {
                    rowAssigned[i] = true;
                    colAssigned[j] = true;
                    totalCost += originalCost[i][j];
                    // System.out.println("Assign workers " + (i + 1) + "-> job " + (j + 1));
                }
            }
        }
        
        for (int i = 0; i < n; i++) {
            for(int j=0;j<n;j++){
                System.out.print(originalCost[i][j]+"\t");
            }
            System.out.println();
        }
        System.out.println("Total Maximum Cost:"+totalCost);
    }
    public static void main(String[] args) {
        int[][] cost = {
            {240, 300, 225, 300},
            {360, 450, 250, 300},
            {144, 180, 150, 200},
            {240, 300, 225, 180}
        };
        int n = cost.length;
        int[][] newCost = new int[n][n];
        findRelativeLoseMatrix(newCost, cost);
    }
}
