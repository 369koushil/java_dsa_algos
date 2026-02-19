class Solution {
    public int[] replaceElements(int[] arr) {
        int crr=arr[arr.length-1];
        int max=arr[arr.length-1];        
        arr[arr.length-1]=-1;
       for(int i=arr.length-2;i>=0;i--){
          crr=arr[i];
          arr[i]=max;
          max=Math.max(max,crr);
       }
       return arr;
    }
    
}