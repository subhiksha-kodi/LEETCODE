class Solution {
    public static void solve (int l, int[] nums, List<Integer> curr, List<List<Integer>> ans, int[] vis){
        if (l==nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for (int i=0;i<nums.length;i++){
            if (vis[i]==1) continue;
            vis[i]=1;
            curr.add(nums[i]);
            solve(l+1,nums,curr,ans,vis);
            curr.remove(curr.size()-1);
            vis[i]=0;
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<Integer> curr=new ArrayList<>();
        List<List<Integer>> ans=new ArrayList<>();
        int[] vis=new int[nums.length];
        solve(0,nums,curr,ans,vis);
        return ans;
    }
}