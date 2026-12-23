class Solution {
    public int searchInsert(int[] nums, int t) 
    {
     for(int i=0;i<nums.length;i++)
     {
        if(t<=nums[i])
        return i;
     }
     return nums.length;   
    }
}
