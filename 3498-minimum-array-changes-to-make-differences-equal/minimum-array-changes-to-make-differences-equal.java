class Solution {
    public int minChanges(int[] nums, int k) {
        int n=nums.length;
        int[] diff=new int[k+2];
        for (int i=0;i<n/2;i++){
            int x=Math.min(nums[n-i-1],nums[i]);
            int y=Math.max(nums[n-i-1],nums[i]);
            
            int d=y-x;

            int t=Math.max(y,k-x);

            diff[0]+=1;
            diff[d]-=1;
            diff[d+1]+=1;
            diff[t+1]+=1;
        }

        int ans=n;
        int count=0;

        for (int i=0;i<=k;i++){
            count+=diff[i];
            ans=Math.min(ans,count);
        }
        return ans;
    }
}