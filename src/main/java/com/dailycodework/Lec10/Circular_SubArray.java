import java.util.*;
public class Circular_SubArray {

    /*
1
7
8 -8 9 -9 10 -11 12
    */
    public static void main(String args[]) {
        Scanner ck = new Scanner(System.in);
        int k = ck.nextInt();
        while(k-->0){
        int kc = ck.nextInt();
        int[]kxvx = new int[kc];
            for(int i=0;i<kxvx.length;i++){
                kxvx[i]=ck.nextInt();
            }
        //sum of array    
        int sum = Array_Sum(kxvx);
        //case 1 
        int maxSum = kadaneMax(kxvx);
        //helper case 2
        int minSum = kadaneMin(kxvx);
        // case
        int cirSum = sum - minSum;
        //check
        if(maxSum>0){
            System.out.println(Math.max(maxSum,cirSum));
        }else{
        //normal
        System.out.println(maxSum);
        }
        }
    }
    public static int Array_Sum(int[]kxvx){
        int sum = 0;
        for(int i=0;i<kxvx.length;i++){
            sum+=kxvx[i];
        }
        return sum;
    }
    public static int kadaneMax(int[]kxvx){
        int ans = kxvx[0];
        int sum = kxvx[0];
        for(int i=1;i<kxvx.length;i++){
            sum=Math.max(sum+kxvx[i],kxvx[i]);
            ans=Math.max(ans,sum);
        }
        return ans;
    }
    public static int kadaneMin(int[]kxvx){
        int ans = kxvx[0];
        int sum = kxvx[0];
        for(int i=1;i<kxvx.length;i++){
            sum=Math.min(sum+kxvx[i],kxvx[i]);
            ans=Math.min(ans,sum);
        }
        return ans;
    }
}