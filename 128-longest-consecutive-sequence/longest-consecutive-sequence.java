class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;

        if(n==0){
            return 0;
        }

        Set<Integer> values = new HashSet<>();

        for(int value : nums){
            values.add(value);
        }

        int longestConSeq = 0;

        for(int value : values){
            if(values.contains(value-1)){
                continue;
            }

            int currentvalue = 1;
            int nextvalue = value+1;

            while(values.contains(nextvalue)){
                currentvalue++;
                nextvalue++;
            }
            longestConSeq = Math.max(longestConSeq, currentvalue);
        }
        return longestConSeq;
    }
}