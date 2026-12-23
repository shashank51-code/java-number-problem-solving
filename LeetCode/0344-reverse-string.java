class Solution 
{
    public void reverseString(char[] s) 
    {
        int end=s.length-1;;
        for(int i=0;i<s.length;i++)
        {
            if(i>end)
            {
                break;
            }
            char t=s[i];
            s[i]=s[end];
            s[end]=t;
            end--;
        }
        for(int i=0;i<s.length;i++)
        {
            System.out.print(s[i]);
        }
        
    }
}
