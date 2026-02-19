import java.util.Stack;

public class Prefixinfix {
    static String prefix_to_infix(String exp){
     Stack<String>s=new Stack<>();
     for(int i=exp.length()-1;i>=0;i--){
        char c=exp.charAt(i);
        if(c>='A'&&c<='Z'||c>='a'&&c<='z'||c>='0'&&c<='9'){
            s.push(String.valueOf(c));
        }else{
            if(!s.empty()){
            String s1=s.pop();
            String s2=s.pop();
            s.push("("+s1+c+s2+")");
            }
        }
     } return s.peek();
    }

    public static void main(String[] args) {
        System.out.print(prefix_to_infix("*+PQ-MN"));
    }
}
