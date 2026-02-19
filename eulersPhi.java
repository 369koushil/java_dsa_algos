public class eulersPhi{
    static int euler(int n){
        int ans=n;
        for(int i=2;i*i<=n;i++){
           if(n%i==0){
            ans=ans-ans/i;
              while(n%i==0){
                n=n/i;
              }
           }
        }
        if(n>1){
            return n-1;
        }return ans;
    }

    
    public static void main(random args[]){
 int ans=euler(46);
 System.out.println(ans);
    }
}