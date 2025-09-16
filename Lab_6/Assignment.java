import java.util.*;
 
public class Assignment {
 
    public static void labelIt(int[][] cost, int[] lx) {
        int n = cost.length;
        for(int i = 0; i < n; i++)
            for(int j = 0; j < n; j++)
                lx[i] = Math.max(lx[i], cost[i][j]);
    }
 
    public static void addTree(int x, int prevX, boolean[] inTreeX, 
        int[] prev, int[] slack, int[] slackX,
         int[] lx, int[] ly, int[][] cost) {
        inTreeX[x] = true;
        prev[x] = prevX;
        for(int y = 0; y < slack.length; y++) {
            if (lx[x] + ly[y] - cost[x][y] < slack[y]) {
                slack[y] = lx[x] + ly[y] - cost[x][y];
                slackX[y] = x;
            }
        }
    }
 
    public static void updateLabels(boolean[] inTreeX, boolean[] inTreeY,
         int[] slack, int[] lx, int[] ly) {
        int n = slack.length;
 
        int delta = Integer.MAX_VALUE;
 
        for(int y = 0; y < n; y++)
            if(!inTreeY[y])
                delta = Math.min(delta, slack[y]);
 
        for(int x = 0; x < n; x++)
            if(inTreeX[x])
                lx[x] -= delta;
 
        for(int y = 0; y < n; y++)
            if(inTreeY[y])
                ly[y] += delta;
 
        for(int y = 0; y < n; y++)
            if(!inTreeY[y])
                slack[y] -= delta;
 
    }
 
    public static void augment(int[][] cost, int[] match, boolean[] inTreeX, 
        boolean[] inTreeY, int[] prev, int[] xy, int[] yx, 
        int[] slack, int[] slackX, int[] lx, int[] ly) {
 
        // augmenting path algorithm
        int n = cost.length;
 
        // check if we have found a perfect matching
        if(match[0] == n)
            return;
 
        int x = 0, y = 0, root = 0;
 
        Queue<Integer> q = new LinkedList<>();
 
        // find root of tree
        for(int i = 0; i < n; i++) {
 
            if(xy[i] == -1) {
                q.add(root = i);
                prev[i] = -2;
                inTreeX[i] = true;
                break;
            }
        }
 
        // initialize slack
        for(int i = 0; i < n; i++) {
            slack[i] = lx[root] + ly[i] - cost[root][i];
            slackX[i] = root;
        }
 
        // BFS to find augmenting path
        while(true) {
 
            // building tree with BFS cycle
            while(!q.isEmpty()) {
 
                // current vertex
                x = q.poll();
 
                //iterate through all edges in equality graph
                for(y = 0; y < n; y++) {
                    if(lx[x] + ly[y] - cost[x][y] == 0 && !inTreeY[y]) {
 
                        // if y is an exposed vertex in Y
                        // found, so augmenting path exists
                        if(yx[y] == -1) {
                            x = slackX[y];
                            break;
                        } 
                        
                        // else just add y to inTreeY
                        else {
                            inTreeY[y] = true;
 
                            // add vertex yx[y], which is 
                            // matched with y, to the queue
                            q.add(yx[y]);
 
                            // add edges (x, y) and (y, yx[y]) to the tree
                            addTree(yx[y], x, inTreeX, prev, 
                            slack, slackX, lx, ly, cost);
                        }
                    }
                }
 
                // augmenting path found
                if(y < n)
                    break;
            }
 
            // augmenting path found
            if(y < n)
                break; 
 
            // else improve labeling
            updateLabels(inTreeX, inTreeY, slack, lx, ly);
 
            for(y = 0; y < n; y++) {
 
                if(!inTreeY[y] && slack[y] == 0) {
 
                    // if y is an exposed vertex in Y
                    // found, so augmenting path exists
                    if(yx[y] == -1) {
                        x = slackX[y];
                        break;
                    } 
                    
                    // else just add y to inTreeY
                    else {
                        inTreeY[y] = true;
 
                        // add vertex yx[y], which is matched with y, to the queue
                        if(!inTreeX[yx[y]]) {
                            q.add(yx[y]);
 
                            // add edges (x, y) and (y, yx[y]) to the tree
                            addTree(yx[y], slackX[y], inTreeX, prev, 
                            slack, slackX, lx, ly, cost);
                        }
                    }
                }
            }
 
            // augmenting path found
            if(y < n)
                break;
        }
 
        if(y < n) {
 
            // augmenting path found
            match[0]++;
 
            // update xy and yx
            for(int cx = x, cy = y, ty; 
                cx != -2; cx = prev[cx], cy = ty) {
                ty = xy[cx];
                xy[cx] = cy;
                yx[cy] = cx;
            }
 
            // reset inTreeX and inTreeY
            Arrays.fill(inTreeX, false);
            Arrays.fill(inTreeY, false);
 
            // recall function, go to step 1 of the algorithm
            augment(cost, match, inTreeX, inTreeY, 
            prev, xy, yx, slack, slackX, lx, ly);
        }
    }
 
    public static int findMinCost(int[][] cost) {
        int n = cost.length;
 
        // convert cost matrix to profit matrix
        // by multiplying each element by -1
        for(int i = 0; i < n; i++)
            for(int j = 0; j < n; j++)
                cost[i][j] = -1 * cost[i][j];
 
        // to store the results
        int result = 0;
 
        // number of vertices in current matching
        int[] match = new int[]{0};
 
        int[] xy = new int[n];
        int[] yx = new int[n];
        int[] lx = new int[n];
        int[] ly = new int[n];
        int[] slack = new int[n];
        int[] slackX = new int[n];
        int[] prev = new int[n];
 
        Arrays.fill(xy, -1);
        Arrays.fill(yx, -1);
 
        boolean[] inTreeX = new boolean[n];
        boolean[] inTreeY = new boolean[n];
 
        labelIt(cost, lx);
 
        augment(cost, match, inTreeX, inTreeY, prev, 
            xy, yx, slack, slackX, lx, ly);
 
        for(int i = 0; i < n; i++) {
            result += cost[i][xy[i]];
        }
        return -1 * result;
    }
 
    public static void main(String[] args) {
        int[][] cost = {
            {11, 17, 8, 16, 20},
            {9, 7, 12, 6, 15},
            {13, 16, 15, 12, 16},
            {21, 24, 17, 28, 26},
            {14, 10, 12, 11, 13}
        };
        System.out.println(findMinCost(cost));
    }
}