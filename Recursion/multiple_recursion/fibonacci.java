

public class fibonacci {
    static void fb_iterative(int n){
        int fbarr[]=new int[n+1];
        fbarr[0]=0;
        fbarr[1]=1;
        for(int i=2;i<fbarr.length;i++){
           fbarr[i]=fbarr[i-1]+fbarr[i-2];
        }
        System.out.print( fbarr[n]);
    }
    static int fb(int n){
        if(n<=1)return n;
        return fb(n-1)+fb(n-2);
    }
    public static void main(String[] args) {
        System.out.println(fb(5));
        fb_iterative(5);

    }
}
