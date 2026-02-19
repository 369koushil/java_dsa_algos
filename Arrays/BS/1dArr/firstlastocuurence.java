class solution {
    public int[] searchRange(int[] nums, int target) {
        int n = nums.length;
        int lb = findLowerBound(nums, target);
        if (lb == n || nums[lb] != target) {
            return new int[] {-1, -1}; 
        }
        int hb = findUpperBound(nums, target) - 1; 
        return new int[] {lb, hb};
    }

    private int findLowerBound(int[] nums, int target) {
        int l = 0, h = nums.length;
        while (l < h) {
            int m = l + (h - l) / 2;
            if (nums[m] >= target) {
                h = m;
            } else {
                l = m + 1;
            }
        }
        return l;
    }

    private int findUpperBound(int[] nums, int target) {
        int l = 0, h = nums.length;
        while (l < h) {
            int m = l + (h - l) / 2;
            if (nums[m] > target) {
                h = m;
            } else {
                l = m + 1;
            }
        }
        return l;
    }
}


