package combinations;
import java.util.*;
class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result=new ArrayList<>();
        List<Integer>current=new ArrayList<>();
        combinationSum3solve(1,k,n,result,current,0);
        return result;
    }

    public void combinationSum3solve(int idx,int k,int n,List<List<Integer>> result,List<Integer>current,int sum){
    

   if(sum>n)return;    
   if(sum==n){
    if(k==0)result.add(new ArrayList<>(current));
    return;
   }
   
   if(idx==10)return;

   

     sum+=idx;
     current.add(idx);
     combinationSum3solve(idx+1,k-1,n,result,current,sum);
     sum-=idx;
     current.remove(current.size()-1);
     combinationSum3solve(idx+1,k,n,result,current,sum);

    }
}
