class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n=nums.length;
        int[] arr=nums.clone();

        Arrays.sort(arr);
        int left=0;
        int right=n-1;

        while (left<n && nums[left]==arr[left]){
            left++;
        }

        while (right>=0 && nums[right]==arr[right]){
            right--;
        }

        if (left>right) return 0;
        else return right-left+1;
    }
}