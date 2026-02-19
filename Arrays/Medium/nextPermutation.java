class Solution {
    static void reverse(int nums[],int i,int j){
        while(i<=j){
            int temp=nums[i];
            nums[i]=nums[j];
            nums[j]=temp;
            i++;
            j--;
        }
    }
    public void nextPermutation(int[] nums) {
        int breakIDX=-1;
        for(int i=nums.length-2;i>=0;i--){
          if(nums[i]<nums[i+1])breakIDX=i;break;
        }
        if(breakIDX==-1){reverse(nums,0,nums.length-1);return;}
        for(int i=nums.length-1;i>breakIDX;i--){
            if(nums[i]>nums[breakIDX]){
                int temp=nums[i];
                nums[i]=nums[breakIDX];
                nums[breakIDX]=temp;
                break;
            }
        }reverse(nums,breakIDX+1,nums.length-1);
       
        
    }
}