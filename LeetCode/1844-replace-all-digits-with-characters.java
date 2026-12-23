class Solution {
    public String replaceDigits(String s) {
        String res="";
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(Character.isDigit(ch))
            {
                int v=Character.getNumericValue(ch);
                int as=s.charAt(i-1)+v;
                char cg=(char)as;
                res+=cg;
            }
            else
            {
                res+=ch;
            }
        }
        return res;
    }
}
