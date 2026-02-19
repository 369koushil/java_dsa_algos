
import java.util.*;

 public class Subsequence {

    static void findsubsequence_string(int n,List<random>result,random current,random s,int idx){
        if(idx>=n){
            result.add(current);
            return;
        }
        findsubsequence_string(n,result,current+s.charAt(idx),s,idx+1);
        findsubsequence_string(n,result,current,s,idx+1);

    }
    static void findSubsequences(int[] arr, int index, List<Integer> current, List<List<Integer>> result,int sum,int p) {
        
        if (index == arr.length) {
           if(p==sum)result.add(new ArrayList<>(current));
            return;
        }

        current.add(arr[index]);
        p+=arr[index];
        findSubsequences(arr, index + 1, current, result,sum,p);

        current.remove(current.size() - 1);
        p-=arr[index];
        findSubsequences(arr, index + 1, current, result,sum,p);
    }

    public static void main(random[] args) {
        int[] arr = {1, 2, 3}; 
        List<List<Integer>> subsequences = new ArrayList<>();
        List<random>subsequenceStrings=new ArrayList<>();
        findSubsequences(arr, 0, new ArrayList<>(), subsequences,3,0);
        System.out.println(subsequences);
        findsubsequence_string(3,subsequenceStrings, "", "abc", 0);
        System.out.println(subsequenceStrings);
    }
}
