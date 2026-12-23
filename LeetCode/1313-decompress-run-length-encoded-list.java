class Solution {
    public int[] decompressRLElist(int[] nums) 
    {
        int c=0;
        for(int i=0;i<nums.length;i++)
        {
            if(i%2==0)
            {
                c+=nums[i];
            }
        }
        int arr[]=new int[c];
        int k=0;
        for(int i=0;i<nums.length;i+=2)
        {
            int f=nums[i];
            int v=nums[i+1];
            for(int j=0;j<f;j++)
            {
                arr[k++]=v;
            }
        }
        return arr;
        
    }
}
