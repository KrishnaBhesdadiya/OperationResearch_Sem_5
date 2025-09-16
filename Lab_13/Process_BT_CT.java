public class Process_BT_CT {
    public static void main(String[] args) {
        String[] process = {"P0","P1","P2","P3"};
        int[] BT = {6,8,7,3};
        int[] CT = new int[BT.length];

        for(int j=0; j<BT.length; j++){
           for(int k=j+1; k<BT.length; k++){
                if(BT[j]>BT[k]){
                    int temp = BT[j];
                    BT[j] = BT[k];
                    BT[k] = temp;

                    String tempstr = process[j];
                    process[j] = process[k];
                    process[k] = tempstr;
                }
            } 
        }
        CT[0] = BT[0];
        for (int i = 1; i < CT.length; i++) {
            CT[i] = CT[i-1]+BT[i];
        }
        // for (Object elem : CT) {
        //     System.out.println(elem);
        // }

        int[] AT = {0,0,0,0};
        int[] TAT = new int[BT.length];
        int[] WT = new int[BT.length];

        for (int i=0; i<CT.length; i++) {
            TAT[i] = CT[i] - AT[i];
        }
        for (int i=0; i<CT.length; i++) {
            WT[i] = TAT[i] - BT[i];
        }

        for (int i=0; i<CT.length; i++) {
            System.out.println(process[i]+" |   "+BT[i]+"   |   "+CT[i]+"   |   "+WT[i]);
        }

    }
}
