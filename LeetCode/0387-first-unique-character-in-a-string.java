class Solution {
    public int firstUniqChar(String s) 
    {
        s=s.toLowerCase();
        for(int i=0;i<s.length();i++)
        {
            int oc=0;
            for(int j=0;j<s.length();j++)
            {
                if(s.charAt(i)==s.charAt(j))
                {
                    oc++;
                    if(oc>1)
                    break;
                }
            }
            if(oc==1)
            {
                return i;
            }
        }
        return -1;
        
    }
}
