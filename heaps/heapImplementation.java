 class heapImplementation {
    int size;
    int currsize=0;
    int heap[];

   public heapImplementation(int n){
           size=n;
           heap=new int[size];
    }
    public heapImplementation(int arr[]){
        heap=arr;
        size=arr.length;
        currsize=size;
    }

    public int insertAndHeapify(int x){
           if(currsize==size)return -1;
           int idx=currsize;
           heap[idx]=x;
           currsize++;
           while(idx>0&&heap[idx]>heap[(idx-1)/2]){
                 int temp=heap[idx];
                 heap[idx]=heap[(idx-1)/2];
                 heap[(idx-1)/2]=temp;
                 idx=(idx-1)/2;
           }
           return currsize;
    }

    public void heapifyAfterInsert(){
         for(int j=(size)/2-1;j>=0;j--){
            stepDownHeapify(j);
         }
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
    public static void main(String[] args) {
        int arr[]={2,4,8,3,9,10};
        heapImplementation h=new heapImplementation(arr);
        h.heapifyAfterInsert();
        // for(int x:arr){
        //     h.insertAndHeapify(x);
        // }

        for(int y:h.heap)System.out.println(y);
    }
}
