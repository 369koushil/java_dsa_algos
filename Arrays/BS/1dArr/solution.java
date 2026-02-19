class Solution {
    public int search(int[] nums, int target) {
      int low=0;
      int high=nums.length-1;
      while(low<=high){
        int mid = low + (high - low) / 2;
         if(nums[mid]==target)return mid;
         if(target>nums[mid]){low=mid+1;
         }
         else{
            high=mid-1;
         }
      }
      return -1;
    }
}


// recursive approach
class dolution {   
    public static int binarySearch(int[] nums, int low, int high, int target) {
        if (low > high) return -1; //Base case.

        // Perform the steps:
        int mid = (low + high) / 2;
        if (nums[mid] == target) return mid;
        else if (target > nums[mid])
            return binarySearch(nums, mid + 1, high, target);
        return binarySearch(nums, low, mid - 1, target);
    }
    public int search(int[] nums, int target) {

    return binarySearch(nums,0,nums.length-1,target);
    }
}
