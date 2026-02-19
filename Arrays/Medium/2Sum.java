
import java.util.*;
class Sum {
  
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int c=target-nums[i];
            if(map.containsKey(c)){
            return new int []{i,map.get(c)};
            }
           
                map.put(nums[i],i);
            
        }return new int [2];
    }

  //only for yes or no approach  
    public boolean twosumSpaceOptimised(int[] nums, int target) {
    Arrays.sort(nums);
     int i=0;
     int j=nums.length-1;
    while(i<j){
        if(nums[i]+nums[j]==target)return true;
        if(nums[i]+nums[j]>target) j--;
        if(nums[i]+nums[j]<target)i++;
    }
       return false;
    }
}




