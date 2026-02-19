package hard;
import java.util.*;
public class palindrome_partioning {
    
   static boolean isPlaindrome(String s, int start,int end){
        while(start<=end){
            if(s.charAt(start)!=s.charAt(end))return false;
            start++;
            end--;
        }
        return true;
    }

    static void palindromerecursion(String s,List<List<String>>result,List<String>current,int idx){
         if(idx==s.length()){
            result.add(new ArrayList<>(current));
            return;
         }

        for(int i=idx;i<s.length();i++){
            if(!isPlaindrome(s,idx,i))continue;
            current.add(s.substring(idx,i+1));
            palindromerecursion(s, result, current, idx+1);
            current.remove(current.size()-1);
        }
    }

    public static void main(String[] args) {
        List<List<String>>result=new ArrayList<>();
        List<String>current=new ArrayList<>();
        palindromerecursion("aabb",result,current,0);
        System.out.println(result);
    }
}
