class Solution {
    public int maxSubArray(int[] nums) {
        int n= nums.length;

        if (n == 0) {
            return 0;
        }
        int maxsum = Integer.MIN_VALUE;
        int cursum =0;

        for(int i=0; i<n;i++){;

            cursum += nums[i];
            maxsum = Math.max(cursum, maxsum);
            
            if(cursum <0){
                cursum=0;
            }

        }
        return maxsum;
    }
}