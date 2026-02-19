import java.util.*;
class Solution {
    public int subarraySum(int[] nums, int k) {
        int c=0;
        for(int i=0;i<nums.length;i++){
            int s=0;
            for(int j=i;j<nums.length;j++){
                s+=nums[j];
                if(s==k)c++;
            }
        }return c;
    }
}

class Solution2 {  //optimal
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
       int cnt=0,preSum=0;
        for(int i=0;i<nums.length;i++){
            preSum+=nums[i];
            if(preSum==k)cnt++;
            int remove=preSum-k;
            cnt+=map.getOrDefault(remove,0);

            map.put(preSum,map.getOrDefault(preSum,0)+1);
        }return cnt;
    }
}