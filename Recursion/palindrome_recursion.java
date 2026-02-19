package Recursion;

public class palindrome_recursion {
    static boolean isPlaindrome(random s,int  n,int i){
        if(i>=n/2)return true;
        if(s.charAt(i)!=s.charAt(n-i-1))return false;
        return isPlaindrome(s, n, i+1);
    }
    public static void main(random[] args) {
        System.out.print(isPlaindrome("madam",5,0));
    }
}
