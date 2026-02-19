import java.util.*;
class Solution {
    public int longestOnes(int[] nums, int k) {
        int l=0,r=0,maxLen=0,zero=0;
        while(r<nums.length){
            if(nums[r]==0)zero++;
            while(zero>k){
                if(nums[l]==0)zero--;
                l++;
            }
            if(zero<=k){
                maxLen=Math.max(maxLen,r-l+1);
            }r++;
        }return maxLen;
    }
}

//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

class Solution2 {
    static void reverse(int a[],int l,int r){
        while(l<=r){
            int temp=a[l];
            a[l]=a[r];
            a[r]=temp;
            l++;
            r--;
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        String arr[]=sc.nextLine().split(" ");
        int arr2[]=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            arr2[i]=Integer.parseInt(arr[i]);
        }
        int d=sc.nextInt();
        d=d%arr2.length;
        reverse(arr2,0,d-1);
        reverse(arr2,d,arr2.length-1);
        reverse(arr2,0,arr2.length-1);
        for(int x:arr2)System.out.print(x+" ");
        sc.close();
    }
}







////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

 class Solution3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int prefix = 1;
        int suffix = 1;
        int max = arr[0];
        for(int i=0;i<n;i++){
            if(prefix == 0) prefix =1;
            if(suffix == 0) suffix =1;
            prefix *= arr[i];
            suffix *= arr[n-i-1];
            max = Math.max(max,Math.max(prefix,suffix));
        }
        System.out.println(max);
        sc.close();
    }
}


///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////


