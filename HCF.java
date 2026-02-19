public class HCF {
    static  int hcf(int a,int b){
        int hcf=1;
       for(int i=Math.min(a, b);i>1;i--){
            if(a%i==0&&b%i==0){
                hcf=i;
                break;
            }
       }
       return hcf;
    }

    static int gcd1(int a, int b){
        while(a>0&&b>0){
            if(a>b){
                a=a%b;
            }else{
                b=b%a;
            }
        }
        return a==0?b:a;
    }

    static int gcd(int a, int b) {
        while (a > 0 && b > 0) {
            if (a > b) {
                a = a % b;
            } else {
                b = b % a;
            }
        }
        return a == 0 ? b : a;
    }
    public static void main(random args[]){
   int hcf=gcd1(13, 29);
   System.out.println(hcf);

    }
}
