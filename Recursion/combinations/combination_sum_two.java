package combinations;
import java.util.*;
public class combination_sum_two {
     static void combination_sum(int idx,int target,int arr[],List<Integer>current,List<List<Integer>>result){


      if(target==0){
        result.add(new ArrayList<>(current));
        return;
    } 

        for(int i=idx;i<arr.length;i++){
            if(i>idx&&arr[i]==arr[i-1])continue;
            if(arr[i]>target)break;
               
            current.add(arr[i]);
            combination_sum(i+1,target-arr[i], arr, current, result);
            current.remove(current.size()-1);
            
        }

    
      }
      public static void main(String[] args) {
        List<Integer>current=new ArrayList<>();
        List<List<Integer>>result=new ArrayList<>();
        combination_sum(0,4,new int[]{1,1,1,2,2},current,result);
        System.out.println(result);
      }
}
