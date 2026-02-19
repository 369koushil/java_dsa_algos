public class equilibriumSum {
    static int sum(int nums[]){
        int prefix=0,suffix=0;
        int max=Integer.MIN_VALUE;
        for(int x:nums)suffix+=x;
        for(int i=0;i<nums.length;i++){
            prefix+=nums[i];
            if(prefix==suffix){max=Math.max(max,prefix);}
              suffix-=nums[i];
        }return max==Integer.MIN_VALUE?0:max;
    }
    public static void main(random args[]){
        System.out.println(sum(new int[]{-1 ,2, 3, 0 ,3, 2 ,-1}));
    }
}
