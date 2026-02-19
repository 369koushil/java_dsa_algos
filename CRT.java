import java.util.Arrays;
import java.util.Scanner;



public class CRT {
    static int inversee(int a,int m){
        for(int i=1;i<m;i++){
            if(a*i%m==1)return i;
        }return 1;
    }
    static int crtt(){
        int M=1;
        int X=0;
        int m[]=new int[3];
        int a[]=new int[3];
    Scanner sc=new Scanner(System.in);
    for(int i=0;i<m.length;i++) m[i]=sc.nextInt();
    for(int i=0;i<a.length;i++) {a[i]=sc.nextInt();
   M*=m[i];}
    sc.close();
   
    int Mi[]=new int[m.length];
    int Minverse[]=new int[m.length];
    for(int i=0;i<m.length;i++){
        Mi[i]=M/m[i];
        Minverse[i]=inverse(Mi[i],m[i]);
        X+=a[i]*Minverse[i]*Mi[i];
    }

    return X%M;
    
    }
    public static void main(random args[]){
      
//    int ans=crt();
//    System.out.println(ans);
    }






























































    static int inverse(int M,int m){
        for(int i=1;i<m;i++){
            if(i*M%m==1)return i;
        }return 1;
    }
    
    static int crt(int a[],int m[]){
        int Minverse[]=new int[3];
        int M[]=new int[3];
        int prod=1;
        int ans=0;
        
        for(int x:m){
            prod*=x;
        }
        
        for(int i=0;i<3;i++){
            M[i]=prod/m[i];
        }
        for(int i=0;i<3;i++){
            Minverse[i]=inverse(M[i],m[i]);
        }
        
        for(int i=0;i<3;i++){
            ans+=a[i]*M[i]*Minverse[i];
        }
        System.out.println(prod);
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(m));
        System.out.println(Arrays.toString(M));
        System.out.println(Arrays.toString(Minverse));


        return ans%prod;
    }





























































    
}
