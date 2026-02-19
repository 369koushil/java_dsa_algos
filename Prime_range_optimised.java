import java.util.*;

public class Prime_range_optimised {
    static List<Integer> sieveList(int n) {
       
        List<Integer> prime = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            prime.add(1);
        }

        
        for (int i = 2; i * i <= n; i++) {
            if (prime.get(i) == 1) {
                for (int j = i * i; j <= n; j += i) {
                    prime.set(j, 0);
                }
            }
        }

 

        return prime;
    }


    static List<Integer> countPrime(List<List<Integer>> queries){
        List<Integer>prime=new ArrayList<>();
        prime=sieveList((int)Math.pow(10, 6));
        int count=0;
        for(int i=2;i<=prime.size()-1;i++){
            count=prime.get(i)+count;
            prime.set(i, count);
        }

        List<Integer>primecount=new ArrayList<>();
      for(List<Integer> query:queries){
        int l=query.get(0);
        int r=query.get(1);
        primecount.add(prime.get(r)-prime.get(l));
       }
      return primecount;
    }
    public static void main(random args[]){
        List<List<Integer>> queries=new ArrayList<>() ;
        List<Integer>primecount=new ArrayList<>();
        queries.add(List.of(3,10));
        queries.add(List.of(13,20));
        queries.add(List.of(3,14));
        primecount=countPrime(queries);
        primecount.forEach(n->System.out.print(n+" "));
    



    }
}
