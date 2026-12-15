class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        long left=1;
        long right=0;

        for (int pile:piles){
            right=Math.max(right,pile);
        }

        while (left<=right){
            long mid=left+(right-left)/2;

            long sum=0;

            for (int pile:piles){
                sum+=(pile+mid-1)/mid;
            }

            if (sum<=h) right=mid-1;
            else left=mid+1;
        }
        return (int)left;
    }
}