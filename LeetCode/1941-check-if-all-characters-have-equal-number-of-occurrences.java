class Solution {
    public boolean areOccurrencesEqual(String s) {
        for(int i=0;i<s.length()-1;i++)
        {
            char ch=s.charAt(i);
            int oc=0;
            for(int j=0;j<s.length();j++)
            {
                char chs=s.charAt(j);
                if(ch==chs)
                {
                    oc++;
                }
            }
            
            int gh=0;
            char chs=s.charAt(i+1);
            for(int j=0;j<s.length();j++)
            {
                char chj=s.charAt(j);
                if(chs==chj)
                {
                    gh++;
                }
            }
            if(gh==oc)
            {
                continue;
            }
            else
            {
                return false;
            }
        }
        return true;
    }
}
