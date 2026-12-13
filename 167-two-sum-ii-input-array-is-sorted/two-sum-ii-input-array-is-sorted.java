class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        HashMap<Integer, Integer> map=new HashMap<>();
        
        for (int i=1;i<=n;i++){
            int key=target-nums[i-1];
            if (map.containsKey(key)){
                int[] res=new int[]{map.get(key),i};
                return res;
            }
            map.put(nums[i-1],i);
        }
        return new int[]{};
    }
}