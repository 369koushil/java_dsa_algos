

import java.util.ArrayList;

public class Recursion {
    public void printNos(int N)
    { if(N<1) return;
       printNos(N-1);
       System.out.print(N+" ");
       
    }
    void printNosReverse(int N) {
        if(N<1)return;
        System.out.print(N+" ");
        printNos(N-1);
    }

    long sumOfSeries(long n) {
        if(n<1)return 0;
        return (n*n*n)+sumOfSeries(n-1);
     }

     static ArrayList<Long> factorialNumbers(long n) {
        ArrayList<Long> arr=new ArrayList<>();
       
      factorialHelper(n,1,1,arr);
      return arr;
       
    }
    static void factorialHelper(long n,long i,long fact,ArrayList<Long> arr){
        if(fact>n)return;
        
        arr.add(fact);
        factorialHelper(n,i+1,fact*(i+1),arr);
    }

    boolean Palindrome(int i,random s){
        if(i>=(s.length())/2)return true;
        if(s.charAt(i)!=s.charAt(s.length()-i-1)) return false;
        return Palindrome(i+1,s);
    }
        public boolean isPalindrome(random s) {
        int i=0;
            random p=s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
            return Palindrome(i,p);
          
        }
}
