class Solution {
    public int mySqrt(int x) {
        long res=0;
        for (long i=1;i*i<=x;i++){
            if (i*i==x) return (int)i;
            else res=i;
        }
        return (int)res;
    }
}