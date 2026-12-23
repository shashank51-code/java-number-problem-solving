class Solution {
    public String mergeAlternately(String word1, String word2) 
    {
       int h = Math.max(word1.length(), word2.length());
        StringBuilder sb=new StringBuilder();

        for(int i=0;i<h;i++)
        {
            if(i<word1.length() && i<word2.length())
            {
                sb.append(word1.charAt(i));
                sb.append(word2.charAt(i));
            }
            else if(i<word1.length())
            {
                sb.append(word1.charAt(i));
            }
            else if(i<word2.length())
            {
                sb.append(word2.charAt(i));
            }
        }
        return sb.toString();
        
    }
}
