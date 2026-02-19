
import java.util.*;
class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length < 1)
            return 0;
        int longest = 1;
        Arrays.sort(nums);
        int cnt = 0;
        int lastsmaller = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] - 1 == lastsmaller) {
                cnt++;
                lastsmaller = nums[i];
            } else if (nums[i] - 1 != lastsmaller) {
                cnt = 1;
                lastsmaller = nums[i];
            }
            longest = Math.max(longest, cnt);
        }
        return longest;
    }
}

class Solution2 {
    public int longestConsecutive(int[] nums) {
        if (nums.length < 1)
            return 0;
        int longest = 1;
        Set<Integer> set = new HashSet<>();
        for (int x : nums) {
            set.add(x);
        }
        for (int it : set) {

            if (!set.contains(it - 1)) {
                int cnt = 1;
                int x = it;
                while (set.contains(x + 1)) {
                    cnt++;
                    x++;
                }
                longest = Math.max(longest, cnt);
            }
        }
        return longest;
    }
}