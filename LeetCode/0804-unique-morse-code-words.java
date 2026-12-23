class Solution {
    public int uniqueMorseRepresentations(String[] words) 
    {
        String[] codes = {
            ".-", "-...", "-.-.", "-..", ".", "..-.",
            "--.", "....", "..", ".---", "-.-", ".-..",
            "--", "-.", "---", ".--.", "--.-", ".-.",
            "...", "-", "..-", "...-", ".--", "-..-",
            "-.--", "--.."
        };

        Set<String> set=new HashSet<>();
        for(int i=0;i<words.length;i++)
        {
            String d=words[i];
            StringBuilder sb=new StringBuilder();
            for(int j=0;j<d.length();j++)
            {
                char ch=d.charAt(j);
                int index=ch-'a';
                sb.append(codes[index]);
            }
            set.add(sb.toString());
        }
        return set.size();
    }
}
