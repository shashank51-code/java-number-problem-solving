class Solution {
    public int countCharacters(String[] words, String chars) 
    {
        int sum=0;
        for(int i=0;i<words.length;i++)
        {
            String s=words[i];
            StringBuilder temp=new StringBuilder(chars);
            String res="";
            for(int j=0;j<s.length();j++)
            {
                char ch=s.charAt(j);

                int index=temp.indexOf(ch+"");
                if(index !=-1)
                {
                    res+=ch;
                    temp.deleteCharAt(index);
                }
                else
                {
                    break;
                }
                // if(chars.contains(ch+""))
                // {
                //     res+=ch;
                // }
            }
            if(res.equals(s))
            {
                sum+=res.length();
            }
        }   
        return sum;
    }
}
