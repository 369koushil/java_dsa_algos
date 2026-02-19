public class heapSort {
    int heap[];
    int size;
    int currsize;

    public heapSort(int arr[]){
        heap=arr;
        size=arr.length;
        currsize=size;
    }

    public void stepDownHeapify(int idx){
        int largest=idx;
        int left=2*idx+1,right=2*idx+2;

        if(left<currsize&&heap[left]>heap[largest]){
            largest=left;
        }
        if(right<currsize&&heap[right]>heap[largest]){
            largest=right;
        }
        if(largest!=idx){
            swap(idx,largest);
            stepDownHeapify(largest);
        }
    }


    public void swap(int x,int y){
        int temp=heap[x];
        heap[x]=heap[y];
        heap[y]=temp;
       }

       
    public void deletion(){
         int del=heap[0];
         heap[0]=heap[currsize-1];
         heap[currsize-1]=del;
         currsize--;
         heapifyAfterInsert();
    }

    public void heapifyAfterInsert(){
        for(int j=(currsize)/2-1;j>=0;j--){
           stepDownHeapify(j);
        }
   }

    public static void main(String[] args) {
        int arr[]={3,5,2,13,4,50};
        heapSort h=new heapSort(arr);
        h.heapifyAfterInsert();
        for(int i=0;i<h.size;i++){
         h.deletion();
        }

        for(int x:h.heap)System.out.print(x+" ");
    }
}
