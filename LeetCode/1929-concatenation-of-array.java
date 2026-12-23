class Solution {
    public int[] getConcatenation(int[] nums) 
    {
        int k=nums.length;
        int n[]=new int[k+k];
        int l=0;
        for(int i=0;i<k*2;i++)
        {
            n[i]=nums[l++];
            if(i==k-1)
            {
                l=0;
            }
        }
        return n;
        
    }
}
