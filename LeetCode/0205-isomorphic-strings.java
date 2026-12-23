class Solution {
    public boolean isIsomorphic(String s, String t) 
    {
        Map<Character,Character> map=new HashMap<>();
        Map<Character,Character> map1=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            char g=t.charAt(i);
            if(map.containsKey(ch))
            {
                char temp=map.get(ch);
                if(temp != g)
                {
                    return false;
                }
            }else
            {

            map.put(ch,g);
            }

            if(map1.containsKey(g))
            {
               // char temp=map.get(g);
                if(map1.get(g) != ch)
                {
                    return false;
                }
            }
            else
            {
                map1.put(g,ch);
            }
        }
        return true;
        
    }
}
