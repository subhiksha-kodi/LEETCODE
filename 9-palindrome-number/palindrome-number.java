class Solution {
    public boolean isPalindrome(int x) {
        String str=Integer.toString(x);
        StringBuilder str1=new StringBuilder(str);
        StringBuilder str2=new StringBuilder(str);
        String str3=str1.reverse().toString();
        if (str2.toString().compareTo(str3.toString())==0) return true;
        return false;

    }
}