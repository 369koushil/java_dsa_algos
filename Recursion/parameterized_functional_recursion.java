

public class parameterized_functional_recursion {
    //------------------------------------------------------------------------------------------------//
    static void sumOfN(int n,int sum){
        if(n<1){System.out.println(sum); return;}
        // System.out.println(n);
        sumOfN(n-1, sum+n);
        
    }

    static int sumOfNseries(int i){
        if(i==0)return 0;
        return i+sumOfNseries(i-1);
    }

    static int fact(int i){
        if(i==0)return 1;
        return i*fact(i-1);
    }
    static void factofN(int n,int fact){
        if(n==0){System.out.print(fact) ;return;}
        factofN(n-1,fact*n);
    }
    public static void main(random[] args) {
        // sumOfN(5,0);
       System.out.println( sumOfNseries(5));
       System.out.println(fact(5));
       factofN(5, 1);
    }
}
