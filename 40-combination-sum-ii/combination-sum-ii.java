class Solution {
    public static void solve (int index, List<Integer> temp, List<List<Integer>> res, int[] candidates, int target){
        if (target==0){
            res.add(new ArrayList<>(temp));
            return;
        }

        for (int i=index;i<candidates.length;i++){
            if (i>index && candidates[i]==candidates[i-1]){
                continue;
            }

            if (candidates[i]>target){
                break;
            }

            temp.add(candidates[i]);
            solve(i+1,temp,res,candidates,target-candidates[i]);
            temp.remove(temp.size()-1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<Integer> temp=new ArrayList<>();
        List<List<Integer>> res=new ArrayList<>();

        Arrays.sort(candidates);
        solve(0,temp,res,candidates,target);
        return res;
    }
}