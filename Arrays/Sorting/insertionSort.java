

public class insertionSort{
    static void insertion(int arr[]){
      for(int i=0;i<=arr.length-1;i++){
        int j=i;
        while(j>0&&arr[j-1]>arr[j]){
            int temp=arr[j-1];
            arr[j-1]=arr[j];
            arr[j]=temp;
            j--;
        }
      }for(int x:arr)System.out.println(x);
    }
    
}

