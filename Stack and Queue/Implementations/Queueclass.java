public class Queueclass {
   private int start =-1,end=-1,crrsize=0,size;
    int queue[];

   public int push(int x){
    if(crrsize>=size)return -1;
    if(crrsize==0){
        start++;
        end++;
        queue[end]=x;
        crrsize++;
    }
    else{
        end=(end+1)%size;
        queue[end]=x;
        crrsize++;
    }
     return end+1;
    }

    public int pop(){
        int ele;
        if(crrsize==0)return -1;
        if(crrsize==1){
            ele=queue[start];
            start=-1;
            end=-1;
            crrsize--;
        }else{
            ele=queue[start];
            start=(start+1)%size;
            crrsize--;
        }
        return ele;
    }

    public int top(){
        if(crrsize==0)return -1;
        return queue[start];
    }
    public int size(){
        return crrsize;
    }

    public Queueclass(int size){
        this.size=size;
        this.queue=new int[size];
    }

    public static void main(String []args){
        Queueclass que=new Queueclass(5);
        System.out.println(que.size());
        System.out.println(que.push(2));
        System.out.println(que.push(3));
        System.out.println(que.push(4));
        System.out.println(que.push(5));
        System.out.println(que.push(6));
        System.out.println(que.push(7));
        System.out.println(que.pop());
        System.out.println(que.pop());
        System.out.println(que.pop());
        System.out.println(que.top());
        System.out.println(que.pop());
        System.out.println(que.pop());
        System.out.println(que.pop());
        System.out.println(que.pop());
    }
}
