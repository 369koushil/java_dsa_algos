package Patterns;
import java.util.*;
public class subsequence_print_as_condition_get_satisified {
    static boolean subsequence(int idx,int target,int sum,int n,int arr[],List<List<Integer>>result,List<Integer> current){
        if(idx==n){
            if(sum==target){
                result.add(new ArrayList<>(current));
                return true;
            }
            else return false;
        }
        
        current.add(arr[idx]);
        sum+=arr[idx];
        if(subsequence(idx+1, target, sum, n, arr,result,current)==true)return true;
        current.remove(current.size()-1);
        sum-=arr[idx];
        if(subsequence(idx+1, target, sum, n, arr, result, current)==true)return true;
        return false;
    }
    public static void main(String[] args) {
        List<List<Integer>>result=new ArrayList<>();
        List<Integer>current=new ArrayList<>();
        subsequence(0, 2, 0, 3, new int[]{1,2,1}, result, current);
        System.out.println(result);
    }
}
