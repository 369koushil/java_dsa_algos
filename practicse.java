

class Solution {
    public int reverse(int x) {
        int y=0;
         while(x!=0){
           int l=x%10;                                         
          if(y>Integer.MAX_VALUE/10||(y==Integer.MAX_VALUE/10&&l>7)) return 0;
          if(y<Integer.MIN_VALUE/10||(y==Integer.MIN_VALUE/10&&l<-8))return 0;
           x=x/10;
           y=y*10+l;
        }
      return y;
    }
    
}








public class practicse {
    public static void main(String args[]){
        int x=23453674;
        int y=0;
        System.out.println();
        while(x>0){
            //  time complexity logntobase10
            int l=x%10;                                         
           System.out.println(l);
           x=x/10;
           y=y*10+l;
        }
        System.out.println(y);
    }
}
