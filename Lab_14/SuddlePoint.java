
public class SuddlePoint{
    public static void main(String[] args) {
        int[][] arr = {
            {-5, 2, 0},
            {5, 6, 4},
            {4, 0, 2}
        };
        int n = arr.length;
        int[] minima = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE};
        int[] maxima = {Integer.MIN_VALUE,Integer.MIN_VALUE,Integer.MIN_VALUE};

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(arr[i][j] < minima[i]){
                    minima[i] = arr[i][j];
                }
            }
        }

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(arr[j][i] > maxima[i]){
                    maxima[i] = arr[j][i];
                }
            }
        }

        int max = Integer.MIN_VALUE;
        int maxIndex = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int minIndex = Integer.MAX_VALUE;

        for(int i=0; i<n; i++){
            if(minima[i] > max){
                max = minima[i];
                maxIndex = i;
            }
        }

        for(int j=0; j<n; j++){
            if(maxima[j] < min){
                min = maxima[j];
                minIndex = j;
            }
        }

        if(min == max){
            System.out.println("Game Point = "+ min);
            System.out.println("Suddle Point = "+ maxIndex);
        }
        else{
            System.out.println("There is no suddle point.");
        }


    }
}