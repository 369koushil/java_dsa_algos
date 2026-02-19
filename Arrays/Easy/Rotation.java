// public class rotation {
    
// }

// //BF Approach  sc is 1 tc n*k
// class Solution {
//     public void rotate(int[] nums, int k) {
//         k = k % nums.length; 
//         for(int i = 0; i < k; i++) {
//             int temp = nums[nums.length - 1];
//             for(int j = nums.length - 1; j > 0; j--) {
//                 nums[j] = nums[j - 1];
//             }
//             nums[0] = temp;  
//         }
//     }
// }

//optimised approach space complexity is 1 and t c is n/2;
public class Rotation {
    static void   reverse(int arr [],int s,int e){
        if(arr.length<=1)return;
        while(s<=e){
            int temp=arr[s];
            arr[s]=arr[e];
            arr[e]=temp;
            s++;
            e--;
        }
    }
    public static void rotate(int[] nums, int k) {
        k=k%nums.length;
        reverse(nums,0,nums.length-1);
        reverse(nums,k,nums.length-1);
        reverse(nums,0,k-1);
        
    }
    public static void main(String args[]){
         int arr[]={10,20,30,40,50};
        rotate(arr,3);
        for(int x:arr)System.out.print(x);
    }
}