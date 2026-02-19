package hard;
import java.util.*;
public class Rat_in_maze {
    
    static void rate_maze_solver(int maze[][],int n,int i, int j,String ans,List<String>result,int visited[][]){

        if(i==n-1&&j==n-1){
            result.add(ans);
            return;
        }

        visited[i][j]=1;
        if(i+1<n&&visited[i+1][j]!=1&&maze[i+1][j]==1){
            
            rate_maze_solver(maze, n, i+1, j, ans+"D", result, visited);
            
        }
        if(j-1>=0&&visited[i][j-1]!=1&&maze[i][j-1]==1){
            
            rate_maze_solver(maze, n, i, j-1, ans+"L", result, visited);
            
        }
        if(j+1<n&&visited[i][j+1]!=1&&maze[i][j+1]==1){
            
            rate_maze_solver(maze, n, i, j+1, ans+"R", result, visited);
            
        }
        if(i-1>=0&&visited[i-1][j]!=1&&maze[i-1][j]==1){
            
            rate_maze_solver(maze, n, i-1, j, ans+"U", result, visited);
            
        }
        visited[i][j]=0;
        
    }
    public static void main(String[] args) {
        List<String>result=new ArrayList<>();
        int visited[][]=new int[4][4];
        int maze[][]={{1,0,0,0},{1,1,0,0},{1,1,0,1},{0,1,1,1}};
        rate_maze_solver(maze, 4, 0, 0, "", result, visited);
        System.out.print(result);
    }
}
