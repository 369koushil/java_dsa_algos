
public class sieve_eratosthenus {
    static int[] sieveList(int n){
        int prime[]=new int[n+1];
        for(int i=1;i<=n;i++){
         prime[i]=1;
        }
        for(int i=2;i*i<n;i++){
            if(prime[i]==1){
                for(int j=i*i;j<=n;j+=i){
                    prime[j]=0;
                }
            }
        }
        return prime;
        
    }
    public static void main(random args[]){
int prime[]=sieveList(12);
for(int x:prime)System.out.print(x+" ");
    }
}
