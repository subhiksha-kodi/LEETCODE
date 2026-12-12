class Solution {
    public String longestPalindrome(String s) {
        int n=s.length();
        String res=new String();
        int max=-1;
        for (int i=0;i<n;i++){
            for (int j=i;j<n;j++){
                String str=s.substring(i,j+1);
                int left=0;
                int right=str.length()-1;
                boolean flag=true;
                while (left<=right){
                    if (str.charAt(left)!=str.charAt(right)){  
                        flag=false;
                        break;
                    }
                    left++;
                    right--;
                }
                if (flag==true){
                    if (str.length()>max){
                        max=str.length();
                        res=str;
                    }
                }
            }
        }
        return res;
    }
}