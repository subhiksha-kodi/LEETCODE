class Solution {
    public static void solve (int index, List<Integer> temp, List<List<Integer>> res, int[] nums, int target){
        if (target==0){
            res.add(new ArrayList<>(temp));
            return;
        }

        for (int i=index;i<nums.length;i++){
            if (i>index && nums[i]==nums[i-1]){
                continue;
            }
            if (nums[i]>target){
                break;
            }

            temp.add(nums[i]);
            solve(i+1,temp,res,nums,target-nums[i]);
            temp.remove(temp.size()-1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        List<Integer> temp=new ArrayList<>();
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(nums);
        solve (0,temp,res,nums,target);
        return res;
    }
}