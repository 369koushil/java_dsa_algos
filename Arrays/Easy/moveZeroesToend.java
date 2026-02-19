
public class moveZeroesToend {
    
}


class Solution {
    public void moveZeroes(int[] nums) {
        
        int j=-1;
         for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                j=i;
                break;
            }
         }
         if(j<0)return;
      
      for(int i=j+1;i<nums.length;i++){
        if(nums[i]!=0){
            int temp=nums[j];
            nums[j]=nums[i];
            nums[i]=temp;
            j++;
        }
      }
    }
}//space complexity is 1 time complexity n worst

//we can do using the copy to another array replace remining elemnts with zero









