class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        if (bloomDay.length<(long)m*k){
            return -1;
        }

        else{
            int left=1;
            int right=1;
            int res=-1;
            
            for (int num:bloomDay){
                right=Math.max(num,right);
            }

            while (left<=right){
                int mid=left+(right-left)/2;

                int adjacent=0;
                int bouquets=0;

                for (int day:bloomDay){
                    if (day<=mid){
                        adjacent++;
                        if (adjacent==k){
                            bouquets++;
                            adjacent=0;
                        }
                    }
                    else adjacent=0;
                }

                if (bouquets>=m){
                    res=mid;
                    right=mid-1;
                }
                else{
                    left=mid+1;
                }
            }
            return res;
        }
    }
}