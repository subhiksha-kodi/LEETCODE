class Solution {
    public String longestPalindrome(String s) {
        int n=s.length();
        int max=0;
        String res=new String();
        for (int i=0;i<n;i++){
            for (int j=i;j<n;j++){
                int left=i;
                int right=j;
                boolean flag=true;
                while (left<=right){
                    if (s.charAt(left)!=s.charAt(right)){
                        flag=false;
                        break;
                    }
                    left++;
                    right--;
                }
                if (flag==true){
                    if (j-i+1>max){
                        max=j-i+1;
                        res=s.substring(i,j+1);
                    }
                }
            }
        }
        return res;
    }
}