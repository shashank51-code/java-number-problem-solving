class Solution {
    public String reverseWords(String s) 
    {

        StringBuilder sb=new StringBuilder();
        String arr[]=s.split(" ");
        for(int i=0;i<arr.length;i++)
        {
            String g=arr[i];
            for(int j=g.length()-1;j>=0;j--)
            {
                sb.append(g.charAt(j));
            }
            if(i<arr.length-1)
            {
                sb.append(" ");
            }
        }
        return sb.toString();
        
    }
}
