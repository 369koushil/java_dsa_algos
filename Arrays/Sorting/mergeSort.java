import java.util.ArrayList;

public class mergeSort {

    static void mergeSorting(char arr[],int low,int high){
        if(low>=high)return;
        int mid=(low+high)/2;
        mergeSorting(arr, low, mid);
        mergeSorting(arr, mid+1, high);
        merge(arr, low, mid, high);
    }

    static void merge(char arr[],int low ,int mid,int high){
       ArrayList<Character> temp = new ArrayList<>();     //use int arr here becoz takes less time in arralist it will hold objects so methods will take time  ///////////////int arr of size high-low+1;
       int left=low;
       int right=mid+1;
       while (left<=mid&&right<=high) {
        if(arr[left]-'a'<=arr[right]-'a'){
            temp.add(arr[left]);
            left++;
        }else{
       temp.add(arr[right]);
       right++;
        }
       }

       while(left<=mid){
        temp.add(arr[left]);
        left++;
       }
       while (right <= high) {
        temp.add(arr[right]);
        right++;
    }
    for(int i=low;i<=high;i++){
        arr[i]=temp.get(i-low);
    }
    }
    public static void main(String args[]){
        char arr[]={'P','D','G','F','U','A'};
        mergeSorting(arr,0,5);
        for(char x:arr)System.out.println(x);
    }
}


