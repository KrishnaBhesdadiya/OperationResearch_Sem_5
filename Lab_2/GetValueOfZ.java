package Lab_2;
import  java.util.*;
public class GetValueOfZ {
    public static void main(String[] args) {
        int x1 = 0;
        int x2 = 0;
        int z1 = 0;
        int z2 = 0;
        int z = 0;
        int temp = 0;
        System.out.println("Print");
        for(x1 = 0; x1<=4; x1++){
            for(x2 = 0; x2<=4; x2++){
                if (x1+x2 <= 4 ) {
                    temp = 3*x1 + 2*x2;
                    if(temp > z){
                        z=temp;
                        z1 = x1;
                        z2 = x2;
                    }
                }
            }
        }
        
        System.out.println("Z = "+z);
        System.out.println("x1:"+ z1 + " x2:" + z2);
    }
}