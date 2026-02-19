package graphs;

import java.util.*;

public class Disjointset {
    List<Integer>rank=new ArrayList<>();
    List<Integer>parent=new ArrayList<>();
    List<Integer>size=new ArrayList<>();
    Disjointset(int n){
        for(int i=0;i<n;i++){
            rank.add(0);
            parent.add(i);
            size.add(1);
        }
    }

    int findpar(int node){
        if(parent.get(node)==node)return node;
        int ulp=findpar(parent.get(node));
        parent.set(node,ulp);
        return ulp;
    }


    void unionBySize(int x,int y){
        int ulpx=findpar(x);
        int ulpy=findpar(y);
        if(ulpx==ulpy)return;
        if(size.get(ulpx)<size.get(ulpy)){
            parent.set(ulpx,ulpy);
            size.set(ulpy,size.get(ulpy)+size.get(ulpx));
        }else{
            parent.set(ulpy,ulpx);
            size.set(ulpx,size.get(ulpx)+size.get(ulpy));
        }
    }
    void unionByRank(int x, int y){
        int ulpx=findpar(x);
        int ulpy=findpar(y);
        if(ulpx==ulpy)return;
        if(rank.get(ulpx)<rank.get(ulpy)){
             parent.set(ulpx,ulpy);
        }
        else if(rank.get(ulpy)<rank.get(ulpx)){
            parent.set(ulpy,ulpx);
        }
        else{
            parent.set(ulpx,ulpy);
            rank.set(ulpy, rank.get(ulpy) + 1); 
        }

    }
    
}
