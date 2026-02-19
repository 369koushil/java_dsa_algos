package hard;
import java.util.*;
public class nQueens_optimised {

    static  List<String> construct(char board[][]){
        List<String>current=new ArrayList<>();
        for(int i=0;i<board.length;i++){
            String s=new String(board[i]);
            current.add(s);
        }
        return current;
     }

    static void solve(List<List<String>>result,int col,int iD[],int dD[],int n ,int r[],char board[][]){
        
        if(col==n){
            result.add(construct(board));
            return;
        }


        for(int row=0;row<n;row++){
            if(r[row]!=1&&iD[row+col]!=1&&dD[n-1+col-row]!=1){
                r[row]=1;
                iD[row+col]=1;
                dD[n-1+col-row]=1;
             board[row][col]='Q';
             solve(result,col+1,iD,dD,n,r,board);
             board[row][col]='.';
             r[row]=0;
             iD[row+col]=0;
                dD[n-1+col-row]=0;
            }
        }
    }

    public  static void main(String args[]){
        int n=8;
        List<List<String>>result=new ArrayList<>();
        char board[][]=new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='.';
            }
        }
        int iD[]=new int[2*n-1];
        int dD[]=new int[2*n-1];
        int r[]=new int[n];
        solve(result,0,iD,dD,n,r,board);
        result.forEach(x->System.out.println(x));
     }
}
