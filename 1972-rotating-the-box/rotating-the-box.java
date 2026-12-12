class Solution {
    public char[][] rotateTheBox(char[][] boxGrid) {
        int old_row=boxGrid.length;
        int old_col=boxGrid[0].length;

        char[][] res=new char[old_col][old_row];
        
        for (char[] ch:res){
            Arrays.fill(ch,'.');
        }

        int new_row=res.length-1;
        int new_col=0;

        for (int i=old_row-1;i>=0;i--){
            for (int j=old_col-1;j>=0;j--){
                if (boxGrid[i][j]=='#'){
                    res[new_row][new_col]='#';
                    new_row--;
                }

                else if (boxGrid[i][j]=='*'){
                    res[j][new_col]='*';
                    new_row=j-1;
                }
            }
            new_row=old_col-1;
            new_col++;
        }
        return res;
    }
}