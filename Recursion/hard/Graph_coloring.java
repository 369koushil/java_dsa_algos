package hard;
import java.util.*;
public class Graph_coloring{
    static boolean graph_color_solve(int m,int color[],int node,List<Integer>graph[]){
       
        if(node==graph.length){
            return true;
        }
        for(int idx=1;idx<=m;idx++){

            if(isPossible(idx,node,color,graph)){
                color[node]=idx;
                if(graph_color_solve(m, color, node+1,graph))return true;
                color[node]=0;
            }
        }

        return false;
    }

    static boolean isPossible(int idx,int node,int color[],List<Integer>graph[]){
        for(int n:graph[node]){
            if(color[n]==idx)return false;
        }
        return true;
    }
    public static void main(String[] args) {
        @SuppressWarnings("unchecked")
        List<Integer>graph []=new ArrayList[4];
        graph[0]=new ArrayList<Integer>(List.of(1,2,3));
        graph[1]=new ArrayList<Integer>(List.of(0,2,3));
        graph[2]=new ArrayList<Integer>(List.of(0,1));
        graph[3]=new ArrayList<Integer>(List.of(0,1));
        
        int color[]=new int[graph.length];

        System.out.print(graph_color_solve(3, color, 0, graph));
    }
}