package combinations;
import java.util.*;
class Solution {
    public static ArrayList<ArrayList<Integer>> printUniqueSubsets(int[] nums) {
         ArrayList<ArrayList<Integer>>result=new ArrayList<>();
         ArrayList<Integer>current=new ArrayList<>();
         Arrays.sort(nums);
         printUniqueSubsetssolve(0,result,current,nums);
         return result;
    }
    
    static void printUniqueSubsetssolve(int idx,ArrayList<ArrayList<Integer>>result,ArrayList<Integer>current,int nums[]){
        result.add(new ArrayList<>(current));
        
        for(int i=idx;i<nums.length;i++){
            if(i>idx&&nums[i]==nums[i-1])continue;
            current.add(nums[i]);
            printUniqueSubsetssolve(i+1,result,current,nums);
            current.remove(current.size()-1);
        }
    }
}