class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int[] arr=nums.clone();
        int n=nums.length;
        Arrays.sort(arr);

        int left=0;
        int right=n-1;

        while (left<n && arr[left]==nums[left]){
            left++;
        }

        while (right>=0 && arr[right]==nums[right]){
            right--;
        }

        if (left>=right){
            return 0;
        }
        else return right-left+1;
    }
}