package hard;
import java.util.*;
public class Rat_in_maze_optimised {
    static void rat_in_maze(List<String>result,int i,int j,int maze[][],String ans,int di[],int dj[],int visited[][],int n){

        if(i==n-1&&j==n-1){
            result.add(ans);
            return;
        }
        String dir="DLRU";

        for(int idx=0;idx<4;idx++){
            int nexti=i+di[idx];
            int nextj=j+dj[idx];
            if(nexti>=0&&nextj>=0 &&nexti<n&&nextj<n&&visited[nexti][nextj]==0&&maze[nexti][nextj]==1){
                visited[i][j]=1;
              rat_in_maze(result,nexti,nextj,maze, ans+dir.charAt(idx), di, dj, visited, n);
              visited[i][j]=0;
            }
        }
    }

    public static void main(String[] args) {
        int maze[][]={{1,0,0,0},{1,1,0,0},{1,1,0,1},{0,1,1,1}};
        List<String>result=new ArrayList<>();
        int di[]={1,0,0,-1};
        int dj[]={0,-1,1,0};
        int visited[][]=new int[4][4];
        rat_in_maze(result, 0, 0, maze, "", di, dj, visited , 4);
        System.out.println(result);
    }
}
