public class heightOfHeap {

    public static int heapHeight(int totalNodes){
     if(totalNodes==1)return 0;
     int cnt=0;
     while(totalNodes>1){
        totalNodes=totalNodes/2;
        cnt++;
     }
     return cnt;
    }
    public static void main(String[] args) {
        System.out.print(heapHeight(15));
    }
}
