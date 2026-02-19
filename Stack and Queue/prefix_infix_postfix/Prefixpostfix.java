import java.util.Stack;

public class Prefixpostfix {
    static String Postfix_to_prefix(String exp){
     Stack<String>s=new Stack<>();
     for(int i=exp.length()-1;i>=0;i--){
        char c=exp.charAt(i);
        if(c>='A'&&c<='Z'||c>='a'&&c<='z'||c>='0'&&c<='9'){
            s.push(String.valueOf(c));
        }else{
            if(!s.empty()){
                String t1=s.pop();
                String t2=s.pop();
                s.push(t1+t2+String.valueOf(c));
            }
        }
     }
     return s.peek();
    }
    public static void main(String args[]){
        System.out.print(Postfix_to_prefix("/-AB*+DEF"));
    }
}


