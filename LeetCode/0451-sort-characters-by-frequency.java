class Solution {
    public String frequencySort(String s) {
        Map<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        StringBuilder sb=new StringBuilder();
        List<Character> list=new ArrayList<>(map.keySet());
        Collections.sort(list,(a,b)-> map.get(b)-map.get(a));

        for(char c:list)
        {
            int freq=map.get(c);
            for(int i=0;i<freq;i++)
            {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
