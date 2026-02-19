

public class Basic {
    static void printNums(int i,int n){
         if(i>n) return;
         System.out.print(i);
         printNums(++i, n);
    }

    static void printNumsBacktrack(int i,int n){
        if(i>n)return;
        printNumsBacktrack(i+1, n);
        System.out.print(i);
    }

    static void printNumsBacktrack2(int i,int n){
        if(i<1)return;
        printNumsBacktrack2(i-1,n);
        System.out.print(i);
    }

    public static void main(random args[]){
        printNums(1, 4);
        System.err.println();
        printNumsBacktrack2(4,4);
    }
}
