class Solution {
    public boolean detectCapitalUse(String word) {

     int v=word.length();
        
     int dc=0;
    
        for(int i=0;i<v;i++)
        {
            char ch=word.charAt(i);
           if(Character.isUpperCase(ch))
           {
                dc++;
           }
        }   
       if(dc==0)
       {
        return true;
       }
       if(dc==v)
       {
        return true;
       }
       if(dc==1 && Character.isUpperCase(word.charAt(0)))
       {
        return true;
       }
        return false;
    }
}
