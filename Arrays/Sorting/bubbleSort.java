public class bubbleSort {
    static void bubble(int arr[]){
        int n=arr.length;
    for(int i=n-1;i>=1;i--){
        int swap=0;
       for(int j=0;j<=i-1;j++){
        if(arr[j]>arr[j+1]){
             int temp=arr[j];
             arr[j]=arr[j+1];
             
             arr[j+1]=temp;
             swap=1;
        }
       }if(swap==0)break;
    } for(int x:arr)System.out.println(x);
    }

    public static void main (String args[]){
     int arr[]={13,46,24,52,20,9};
     recursiveBubble.recursiveBS(arr,arr.length-1);
     for(int x:arr)System.out.println(x);
    }
}


class recursiveBubble{
    static void recursiveBS(int arr[],int n){

        if(n<1)return;
 for(int j=0;j<=n-1;j++){
    if(arr[j]>=arr[j+1]){
        int temp=arr[j+1];
        arr[j+1]=arr[j];
        arr[j]=temp;
    }
}
recursiveBS(arr, n-1);
    }
}