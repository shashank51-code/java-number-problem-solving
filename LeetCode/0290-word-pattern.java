class Solution {
    public boolean wordPattern(String pattern, String s) 
    {
        Map<Character,String> map=new HashMap<>();
        Map<String,Character> map1=new HashMap<>();
        String word[]=s.split(" ");
        if(pattern.length() != word.length)
        {
            return false;
        }
        for(int i=0;i<pattern.length();i++)
        {
            char ch=pattern.charAt(i);
            
            if(map.containsKey(ch))
            {
                
                if(!map.get(ch).equals(word[i]))
                {
                    return false;
                }
            }else
            {

                map.put(ch,word[i]);
            }
            if(map1.containsKey(word[i]))
            {
                if(map1.get(word[i]) != ch)
                {
                    return false;
                }
            }
            else
            {
                map1.put(word[i],ch);
            }
        }
        return true;
    }
}
