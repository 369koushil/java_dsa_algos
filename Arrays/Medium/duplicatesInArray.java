class Solution {
    public int findDuplicate(int[] nums) {  //hare tortise method without modifying arraand constatn space complexity
       int slow=nums[0];
       int fast=nums[0];
       slow=nums[slow];
       fast=nums[nums[fast]];
       while(slow!=fast){
        slow=nums[slow];
        fast=nums[nums[fast]];
       }
       fast=nums[0];
       while(slow!=fast){
        slow=nums[slow];
        fast=nums[fast];
       }
       return slow;
    }
}

class Solution2{
    public int findDuplicate(int[] nums) { //SC is constant but modifying arr
      
        for(int i=0;i<nums.length;i++){
            int idx=Math.abs(i);
            if(nums[idx]<0)return idx;
            nums[idx]=-nums[idx];
        }
        return -1;

    }
}