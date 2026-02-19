package combinations;
import java.util.*;
class combination{
    static void combination_sum(int idx,List<Integer>current,List<List<Integer>>result,int target,int arr[]){
        if(target==0){
            result.add(new ArrayList<>(current));
            return;
        }
        
        if(idx==arr.length)return;


        if(arr[idx]<=target){
        current.add(arr[idx]);
        combination_sum( idx, current, result, target-arr[idx], arr);
        current.remove(current.size()-1);
        }
        combination_sum( idx+1, current, result, target, arr);
    }
    public static void main(String[] args) {
        List<Integer>current=new ArrayList<>();
        List<List<Integer>>result=new ArrayList<>();
        combination_sum(0, current, result, 8, new int[]{2,2,2,2});
        System.out.print(result);
    }
}