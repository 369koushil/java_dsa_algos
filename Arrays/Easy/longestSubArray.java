import java.util.HashMap;
import java.util.Map;

public class longestSubArray {

    //Brute force approach
    public static int lenOfLongSubarr(int A[], int N, int K) {
        
        int n=A.length;
       int len=0;
       for(int i=0;i<n;i++){
           int s=0;
           for(int j=i;j<n;j++){
               s+=A[j];
               if(s==K)len=Math.max(len,j-i+1);
           }
       }return len;
    }






    public static int lenOfLongSubarr2(int A[], int N, int K) {
        
        Map<Long,Integer>preSumMap=new HashMap<>();
        int len=0;
        long s=0;
        int n=A.length;
        for(int i=0;i<n;i++){
            s+=A[i];
            if(s==K)len=Math.max(len,i+1);
            
            long rem=s-K;

            if(preSumMap.containsKey(rem)){
                int temp=i-preSumMap.get(rem);
                len=Math.max(len,temp);
            } if(!preSumMap.containsKey(s)){
                preSumMap.put(s,i);
            }
        }return len;

    }




   



//optimal for non negative nos in array 

    public static int lenOfLongSubarr3(int A[], int N, int K) {
        
       int len=0;
       int s=A[0];
       int left=0;
       int right=0;
       while(right<N){
           while(left<=right&&s>K){
               s-=A[left];
               left++;
           }
           
           if(s==K)len=Math.max(len,right-left+1);
          
           right++;
           if(right<N) s+=A[right];
           
       }return len;
    }


public static void main(String args[]){
    System.out.print(lenOfLongSubarr2(new int[]{1,2,3,-3,1,1,1,4,2,-3},10,3));
}



}
