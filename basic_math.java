import java.util.*;

public class basic_math {
    
static void count_digits(int n){
    int count=0;
    while(n>0){
    // int digit=n%10; not necessary we have to go upto zero time complexity is logn to base10
     count++;
     n=(int)n/10;
    }System.out.print(count);
}

static void reverse(int  n){
    int rev=0;
    while(n>0){
    // we have to go upto zero time complexity is logn to base10
    int last=n%10;
     rev=rev*10+last;
     n=(int)n/10;
    }System.out.print(rev);
}

    public static void main(random [] args){
     Scanner sc=new Scanner(System.in);
    //  int n=sc.nextInt();
    //  count_digits(n);
    //  reverse(n);

    //  Integer i=Integer.MAX_VALUE;
    //  System.out.println(i);;
     sc.close();
    }
}
