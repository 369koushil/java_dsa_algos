public class Stackclass{
    static int top=-1;
    static int size;
    static int stack[];

    static int push(int x){
       if(top==size-1){
        return -1;
       }
       else{
        top++;
        stack[top]=x;
       }
       return top+1; //returning size
    }

    static int pop(){
        if(top==-1){
            return -1;
        }
        top--;
        return top;
    }

    static int size(){
        return top+1;
    }

    static int top(){
        if(top==-1)return -1;
        return stack[top];
    }

    public static void main(String args[]){

        size=5;
        stack=new int[Stackclass.size];

        System.out.println(push(2));
        System.out.println(push(4));
        System.out.println(push(1));
        System.out.println(push(4));
        System.out.println(push(7));
        System.out.println(push(8));
        System.out.println(pop());
        System.out.println(pop());
        System.out.println(pop());
        System.out.println(pop());
        System.out.println(pop());
        System.out.println(pop());
        System.out.println(pop());
        System.out.println(top());

    }
}