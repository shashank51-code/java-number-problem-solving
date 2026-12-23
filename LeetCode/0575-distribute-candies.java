class Solution 
{
    public int distributeCandies(int[] candyType) 
    {
        int half=candyType.length/2;
        Set<Integer> set=new HashSet<>();
        for(int num: candyType)
        {
            set.add(num);
        }
        if(set.size()>half)
        {
            return half;
        }
        return set.size();
        
    }
}
