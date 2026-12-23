class Solution 
{

    static void rotates(int nums[],int left,int right)
    {
        // left=0;
        // right=nums.length-1;
        while(left<right)
        {
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;
        }
        // for(int n:nums)
        // {
        //     System.out.print(n+" ");
        // }
    }
    public void rotate(int[] nums, int k) 
    {
        int g=nums.length;
        if(g==0) return;
        k%=g;
        rotates(nums,0,g-1);
        rotates(nums,0,k-1);
        rotates(nums,k,g-1);
        
    }
}
