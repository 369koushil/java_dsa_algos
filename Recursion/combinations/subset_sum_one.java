package combinations;
import java.util.*;
class Solution {
    public ArrayList<Integer> subsetSums(int[] arr) {
        
        ArrayList<Integer>result=new ArrayList<Integer>();
        subsetsumsolve(0,0,arr,result);
        return result;
    }
    
    public void subsetsumsolve(int idx,int sum,int arr[],ArrayList<Integer>result){
        
        if(idx==arr.length){
            result.add(sum);
            return;
        }
        
        sum+=arr[idx];
        subsetsumsolve(idx+1,sum,arr,result);
        sum-=arr[idx];
        subsetsumsolve(idx+1,sum,arr,result);
    }
}