import java.util.*;

class Solution {
    public int[] rearrangeArray(int[] nums) {
        ArrayList<Integer> p = new ArrayList<>();
        ArrayList<Integer> N = new ArrayList<>();
        for (int x : nums) {
            if (x > 0)
                p.add(x);
            else {
                N.add(x);
            }
        }
        for (int i = 0; i < nums.length / 2; i++) {

            nums[2 * i] = p.get(i);
            nums[2 * i + 1] = N.get(i);
        }
        return nums;

    }
}

class Solution2
 {
    public int[] rearrangeArray(int[] nums) {
     int res[]=new int[nums.length];
      int p=0;
      int n=1;
     for(int i=0;i<nums.length;i++){
        if(nums[i]>0){
            res[p]=nums[i];
            p+=2;
        }else{
            res[n]=nums[i];
            n+=2;
        }
     }

  return res;
    }
}