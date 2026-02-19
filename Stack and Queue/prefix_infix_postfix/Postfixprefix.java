import java.util.*;

public class Postfixprefix {
    static String Postfix_to_prefix(String exp){
     Stack<String>s=new Stack<>();
     for(int i=0;i<exp.length();i++){
        char c=exp.charAt(i);
        if(c>='A'&&c<='Z'||c>='a'&&c<='z'||c>='0'&&c<='9'){
            s.push(String.valueOf(c));
        }else{
            if(!s.empty()){
                String t1=s.pop();
                String t2=s.pop();
                s.push(String.valueOf(c)+t2+t1);
            }
        }
     }
     return s.peek();
    }
    public static void main(String args[]){
        System.out.print(Postfix_to_prefix("AB-DE+F*/"));
    }
}
