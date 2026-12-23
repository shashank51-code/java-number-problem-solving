class Solution {
    public int lengthOfLastWord(String s) 
    {
        String a[]=s.split(" ");
        int in=a.length;
        String b=a[in-1];
        return b.length();
        
    }
}
