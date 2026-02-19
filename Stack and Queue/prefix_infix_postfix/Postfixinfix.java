import java.util.*;
public class Postfixinfix {
    static String postfix_to_infix(String exp){
     Stack<String>s=new Stack<>();
     for(int i=0;i<exp.length();i++){
        char c=exp.charAt(i);
        if(c>='A'&&c<='Z'||c>='a'&&c<='z'||c>='0'&&c<='9'){
            s.push(String.valueOf(c));
        }else{
            if(!s.empty()){
            String s1=s.pop();
            String s2=s.pop();
            s.push("("+s2+c+s1+")");
            }
        }
     } return s.peek();
    }

    public static void main(String[] args) {
        System.out.print(postfix_to_infix("AB-DE+F*/"));
    }
   
}
