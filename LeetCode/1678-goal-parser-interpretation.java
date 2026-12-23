class Solution {
    public String interpret(String command) 
    {
       StringBuilder sb=new StringBuilder();
        for(int i=0;i<command.length();i++)
        {
            char ch=command.charAt(i);
            if(i<command.length()-1)
            {
                char next=command.charAt(i+1);
                if(ch=='(' && next==')')
                {
                    sb.append('o');
                    i++;
                }
            }
            if(ch!='(' && ch !=')')
            {
                sb.append(ch);
            }
        }
        return sb.toString();
        
    }
}
