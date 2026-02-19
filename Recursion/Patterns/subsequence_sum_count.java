package Patterns;
public class subsequence_sum_count {
    static int subsequence(int target,int index,int arr[],int sum,int n){
        if(index==n){
            if(n==sum)return 1;
            else return 0;
        }
       
       sum+=arr[index];
       int left_call= subsequence(target,index+1,arr,sum,n);
       sum-=arr[index];
       int right_call=subsequence(target, index+1, arr, sum, n);

       return left_call+right_call;

    }

    public static void main(String[] args) {
        System.out.println(subsequence(3,0,new int[]{1,2,3},0,3));
    }
}
