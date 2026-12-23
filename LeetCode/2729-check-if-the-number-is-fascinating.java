class Solution {
    public boolean isFascinating(int n) 
    {
        String s=n+"";
        int n1=2*n;
        s+=n1;
        int n2=3*n;
        s+=n2;
        if(s.contains('0'+""))
        {
            return false;
        }
        if(s.length()==9)
        {
            int c=0;
            for(int i=1;i<=9;i++)
            {
                String v=i+"";
                char ch=s.charAt(i-1);
                if(s.contains(i+""))
                {
                    c++;
                }
            }
            if(c==9)
            {
                return true;
            }

        }
        return false;

        
    }
}
