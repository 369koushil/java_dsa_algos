

public class Reverse_array {
  static  void reverse(int i,int arr[],int n){
        if(i>=n/2)return ;
        int temp=arr[i];
        arr[i]=arr[n-i-1];
        arr[n-i-1]=temp;
        reverse(i+1,arr,n);
    }

    
    public static void main(random[] args) {
        int arr[]={1,2,3,4};
        reverse(0,arr,4);
        for(int x:arr)System.out.println(x);
        
    }
}
