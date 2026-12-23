class Solution {
    public int getLucky(String s, int k) {
        int sum=0;
        String h="";
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            int v=ch-96;
            h+=v;
        }
        while(k>0)
        {
            sum=0;
            for(int i=0;i<h.length();i++)
            {
                char ch=h.charAt(i);
                int v=Integer.parseInt(ch+"");
                sum+=v;
            }
            h=sum+"";
            k--;
        }
        return sum;
    }
}
