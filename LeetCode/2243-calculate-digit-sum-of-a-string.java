class Solution {
    public String digitSum(String s, int k) 
    {
        if(s.length()<=k)
        {
            return s;
        }
        String sum2="";
        for(int i=0;i<s.length();i+=k)
        {
            int end=i+k;
            if(end>s.length())
            {
                end=s.length();
            }
            String sub=s.substring(i,end);
            int sum=0;
            for(int j=0;j<sub.length();j++)
            {
                char ch=sub.charAt(j);
                int v=Integer.parseInt(ch+"");
                sum+=v;
            }
            sum2+=sum;
            
        }
        if(sum2.length()>k)
        {
            return digitSum(sum2,k);
        }
        return sum2;
    }
}
