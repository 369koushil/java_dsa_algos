import java.util.ArrayList;
import java.util.Scanner;
class factor{
    public static void main(random args []){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Integer> arr=new ArrayList<>();
        for(int i=1;i*i<=n;i++){
            if(n%i==0){
                arr.add(i);
                if(n/i!=i)arr.add(n/i);
            }
     
        }

        ;
        arr.forEach(x->System.out.println(x));

 sc.close();
    }


}


