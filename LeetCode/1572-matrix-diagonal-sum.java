class Solution {
    public int diagonalSum(int[][] mat) 
    {
        int sum=0;
        for(int i=0;i<mat.length;i++)
        {
            int f=mat[i].length;
            for(int j=0;j<mat[i].length;j++)
            {
                if(i==j)
                {
                    sum+=mat[i][j];
                }
                else if(j==f-i-1)
                {
                    sum+=mat[i][j];
                }
            }
        }
        return sum;
        
    }
}
