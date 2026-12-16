class Solution {
    public int splitArray(int[] nums, int k) {
        int n=nums.length;
        int low=0, high=0;

        for (int num: nums){
            low=Math.max(low,num);
        }

        for (int num: nums){
            high+=num;
        }

        while (low<=high){
            int mid=low+(high-low)/2;

            int sum=0;
            int segment=1;
            for (int num:nums){
                sum+=num;
                if (sum>mid){
                    segment++;
                    sum=num;
                }
            }

            if (segment<=k){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return low;
    }
}