class Solution {
    public boolean isValid(String s) 
    {
        boolean found=true;
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch=='(' || ch=='{' || ch=='[')
            {
                st.push(ch);
            }
            else
            {
                if(st.isEmpty())
                {
                    return false;
                }

                char k=st.pop();
                if(ch==')' && k!='(' )
                {
                    return false;
                }
                if( ch==']' && k!='[' )
                {
                    return false;
                }
                if(ch=='}' && k!='{')
                {
                     return false;
                }
            } 
        }
        return st.isEmpty();
    }
}
