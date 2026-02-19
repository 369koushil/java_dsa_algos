package hard;
import java.util.*;

public class nQueens {
 static boolean isSafe(int row, int col,char board[][]){
    int duprow=row,dupcol=col;
    while(row>=0&&col>=0){
        if(board[row][col]=='Q')return false;
        row--;
        col--;
    }
    row=duprow;
    col=dupcol;
    while(col>=0){
        if(board[row][col]=='Q')return false;
        col--;
    }
    col=dupcol;
   while(row<board.length&&col>=0){
    if(board[row][col]=='Q')return false;
    row++;
    col--;
   }

    return true;
 }

 static  List<String> construct(char board[][]){
    List<String>current=new ArrayList<>();
    for(int i=0;i<board.length;i++){
        String s=new String(board[i]);
        current.add(s);
    }
    return current;
 }

 static void solve(char board[][],int col,List<List<String>>result){
    if(col==board[0].length){
        result.add(construct(board));
        return;
    }
    for(int row=0;row<board.length;row++){
       if(isSafe(row,col,board)){
       board[row][col]='Q';
       solve(board,col+1,result);
       board[row][col]='.';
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
    solve(board,0,result);
    result.forEach(x->System.out.println(x));
 }
    
}