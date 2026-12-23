class Solution {
    public int differenceOfSum(int[] nums) 
    {
        int sum1=0;
        int sum2=0;
        for(int i=0;i<nums.length;i++)
        {
            sum1+=nums[i];
            int v=nums[i];
            while(v>0)
            {
                int d=v%10;
                sum2+=d;
                v/=10;
            }
        }

        return sum1-sum2;
        
    }
}
