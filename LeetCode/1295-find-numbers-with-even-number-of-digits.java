class Solution {
    public int findNumbers(int[] nums) 
    {
        int c=0;
        for(int i=0;i<nums.length;i++)
        {
            int b=nums[i];
            int cd=0;
            while(b>0)
            {
                b/=10;
                cd++;
            }
            if(cd%2==0)
            {
                c++;
            }

        }
        return c;
        
    }
}
