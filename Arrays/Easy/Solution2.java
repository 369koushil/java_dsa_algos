import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Collections;

 class Union {
    

    public static ArrayList<Integer> findUnion(int arr1[], int arr2[], int n, int m)
    {
       ArrayList<Integer> list=new ArrayList<>();
       
       int i=0;
       int j=0;
       while(i<n&&j<m){
           if(arr1[i]<arr2[j]){
               if(list.size()==0||list.get(list.size()-1)!=arr1[i]){
                   list.add(arr1[i]);
                   i++;
               }
           }else{
               if(list.size()==0||list.get(list.size()-1)!=arr2[j]){
                   list.add(arr2[j]);
                   j++;
               }
           }
       }
       while(j<m){
           if (list.get(list.size()-1) != arr2[j]){
           list.add(arr2[j]);}
       }
       while(i<n){
           if (list.get(list.size()-1) != arr1[j]){
           list.add(arr1[i]);}
       }
       return list;
    }


    
}


class Solution
{
    //Function to return a list containing the union of the two arrays.
    public static ArrayList<Integer> findUnion(int arr1[], int arr2[], int n, int m)
    {
       HashSet <Integer> set=new HashSet<>();
        for(int i=0;i<n;i++){
            set.add(arr1[i]);
        }
        for(int i=0;i<m;i++){
            set.add(arr2[i]);
        }
        ArrayList<Integer> list=new ArrayList<>(set);
        Collections.sort(list);
        return list;
    }
}


public class Solution2{
    
 static ArrayList<Integer> intersection(int arr1[],int arr2[],int n,int m){
    
    ArrayList <Integer>arr=new ArrayList<>();
    int res[]=new int[Math.max(n,m)];
    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            if(arr1[i]==arr2[j]&&res[j]==0){
                arr.add(arr1[i]);
                res[j]=1;
                break;
            }else if(arr1[i]<arr2[j])break;
        }
    }
    return arr;
 }
 public static void main(String args[]){
    int arr1[]={2,6,6,12,15,19};
    int arr2[]={3,6,6,9,12,15,18,19};
    ArrayList <Integer>arr=new ArrayList<>();
    arr=Solution2.intersection(arr1,arr2,6,8);
    Iterator<Integer>it=arr.iterator();
    while(it.hasNext())System.out.println(it.next());
 }
}

