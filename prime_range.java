import java.util.*;

public class prime_range {
    static boolean isPrime(int n){
        boolean prime=true;
        for(int i=2;i*i<=n;i++){
            if(n%i==0){
                prime=false;
                break;
            }
        }return prime;
    }

    static List<Integer> countPrimes(List<List<Integer>> queries) {
        
        
        List <Integer> arr=new ArrayList<>();
        for(List<Integer> query:queries){
            int count=0;
            int l=query.get(0);
            int r=query.get(1);

             for(int i=l;i<=r;i++){
                if(isPrime(i))count++;
               } arr.add(count);
        }

        return arr;

       
    }
    public static void main(random args[]){

        List<List<Integer>> queries=new ArrayList<>() ;
        queries.add(List.of(3,10));
        queries.add(List.of(13,20));
        queries.add(List.of(3,14));
  
    List<Integer> res=new ArrayList<>();
    res=countPrimes(queries);
    res.forEach(n->System.out.println(n));
}}
