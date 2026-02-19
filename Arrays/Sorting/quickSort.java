 class quickSort {

    static void qs(int arr[],int low,int high){
        if(low<high){
            int pivot=pivotReturn(arr,low,high);
            qs(arr,low,pivot-1);
            qs(arr, pivot+1, high);
        }
    }

    static int pivotReturn(int arr[],int low,int high){
       int pivot=arr[low];
       int i=low;
       int j=high;
       while(i<j){
        while(i<high&&arr[i]<=pivot)i++;
        while(j>low&&arr[j]>=pivot)j--;
        if(i<j){
            int temp=arr[j];
            arr[j]=arr[i];
            arr[i]=temp;
        }
       }
       int temp = arr[low];
       arr[low] = arr[j];
       arr[j] = temp;
       
        return j;
    }
    public static void main(String args[]){
     int arr[]={3,2,2,2,2,2,2,2,2,2,2,2,2};
     qs(arr, 0, arr.length - 1);
     for(int x:arr)System.out.println(x);

    }
}

  
