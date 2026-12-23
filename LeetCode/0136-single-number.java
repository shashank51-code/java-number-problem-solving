class Solution {
    public int singleNumber(int[] nums) 
    {
        int v=0;
        for(int i=0;i<nums.length;i++)
        {
            int oc=0;
            for(int j=0;j<nums.length;j++)
            {
                if(nums[i]==nums[j])
                {
                    oc++;
                }
            }
            if(oc==1)
            {
                v=nums[i];
            }
        }
        return v;
        
    }
}
