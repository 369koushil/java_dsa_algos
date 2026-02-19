package Bit_Manipulation;
import java.util.Scanner;

public class Theory {
    static String reverse(String s){
        String ans="";
        for(int i=s.length()-1;i>=0;i--){
            char ch=s.charAt(i);
           ans+=ch;
        }
        return ans;
    }
   static String convertToBinary(int x){
        String s="";
        while(x>0){
            if(x%2==0)s+=0;
            else{
                s+=1;
            }
            x=x/2;
        }
        return reverse(s);
    }

    static int convertToDecimal(String x){
        int sum=0,p=1;
        for(int i=x.length()-1;i>=0;i--){
           if(x.charAt(i)=='1')sum+=p;
           p=p*2;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print(convertToBinary(sc.nextInt()));
        System.out.print(convertToDecimal("1111"));
        sc.close();
        System.out.println(~5);
    }
}
