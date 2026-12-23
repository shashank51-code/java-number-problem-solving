class Solution {
    public int finalValueAfterOperations(String[] operations) 
    {
        int sum=0;
        for(int i=0;i<operations.length;i++)
        {
            String s=operations[i];
            if(s.contains('-'+""))
            {
                sum=sum-1;
            }
            else if(s.contains('+'+""))
            {
                sum=sum+1;
            }
        }
        return sum;
        
    }
}
