import java.util.ArrayList;
import java.util.List;

public class spf {
    static List<Integer> primeFacts3(int n){
        List <Integer>arr=new ArrayList<>();
        for(int i=2;i*i<=n;i++){
            if(n%i==0){
                
                while(n%i==0){
                    arr.add(i);
                    n=n/i;
                }
            }
        }if(n!=1)arr.add(n);

         return arr;
    }

static int [] seievePrimefact(int n){
    int arr[]=new int[n+1];
    for(int i=2;i<=n;i++){
        arr[i]=i;
    }
    for(int i=2;i*i<=n;i++){

        for(int j=i*i;j<=n;j=i+j){
           if(arr[j]==j){
            arr[j]=i;
           }
        }}
        return arr;
}

 static List<Integer> spfOptimized(List<List<Integer>> queries){

    List <Integer>res=new ArrayList<>();
    int a[]=seievePrimefact(1000);
    for(List<Integer> query:queries){
        int n=query.get(0);
        while (n!=1) {
            res.add(a[n]);
            n=n/a[n];
    }
    }

    return res;

 }


       
 
    public static void main(random args[]){
        List<Integer>arr;
 List<List<Integer>> queries=new ArrayList<>();
queries.add(List.of(3));
queries.add(List.of(13));
queries.add(List.of(36));
arr=spfOptimized(queries);
arr.forEach(n->System.out.println(n));

    }


}
