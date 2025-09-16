import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;
public class ProcessDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Example processes
        String[] process = {"P0","P1","P2","P3"};
        int[] BT = {7,4,1,4};
        int n = BT.length;

        int[] AT = new int[n];
        int[] CT = new int[n];
        int[] TAT = new int[n];
        int[] WT = new int[n];

        System.out.println("Enter Arrival Times:");
        for(int i=0; i<n; i++){
            AT[i] = sc.nextInt();
        }

        // Store process info together for easier sorting
        int[][] proc = new int[n][4]; // {index, AT, BT, CT}
        for (int i=0; i<n; i++) {
            proc[i][0] = i;       // index
            proc[i][1] = AT[i];   // arrival time
            proc[i][2] = BT[i];   // burst time
        }

        // Sort by AT first (important for SJF)
        Arrays.sort(proc, Comparator.comparingInt(a -> a[1]));

        int time = 0;
        boolean[] done = new boolean[n];
        int completed = 0;

        while (completed < n) {
            int idx = -1;
            int minBT = Integer.MAX_VALUE;

            // pick process with min BT among those that have arrived
            for (int i=0; i<n; i++) {
                if (!done[i] && proc[i][1] <= time && proc[i][2] < minBT) {
                    minBT = proc[i][2];
                    idx = i;
                }
            }

            if (idx == -1) {
                time++; // idle CPU
            } else {
                time += proc[idx][2];  // execute process
                proc[idx][3] = time;   // completion time
                done[idx] = true;
                completed++;
            }
        }

        // Extract back into CT, TAT, WT
        for (int i=0; i<n; i++) {
            int originalIdx = proc[i][0];
            CT[originalIdx] = proc[i][3];
            TAT[originalIdx] = CT[originalIdx] - AT[originalIdx];
            WT[originalIdx] = TAT[originalIdx] - BT[originalIdx];
        }

        // Print results
        System.out.println("Process | AT | BT | WT");
        for (int i=0; i<n; i++) {
            System.out.println(process[i] + "       | " + AT[i] + "  | " + BT[i] +
                               "  | " + WT[i]);
        }
    }
}