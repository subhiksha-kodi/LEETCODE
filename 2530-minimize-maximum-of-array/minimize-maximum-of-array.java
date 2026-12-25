class Solution {
    public int minimizeArrayValue(int[] nums) {
        int n=nums.length;
        long sum=0;
        long max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            long avg=(sum+i)/(i+1);
            max=Math.max(max,avg);
        }
        return (int)max;
    }
}