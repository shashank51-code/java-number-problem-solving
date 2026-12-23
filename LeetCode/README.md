# LeetCode accepted solutions

A collection of my accepted LeetCode submissions, copied from my submission history. One solution per problem; original code is preserved. Each snippet is meant to be used independently in LeetCode (the platform may supply imports or model classes).

[LeetCode profile](https://leetcode.com/u/wYZbCc4XjG/)

## Java solutions (34)

- [1. Two Sum](#problem-1)
- [20. Valid Parentheses](#problem-20)
- [26. Remove Duplicates From Sorted Array](#problem-26)
- [49. Group Anagrams](#problem-49)
- [121. Best Time To Buy And Sell Stock](#problem-121)
- [125. Valid Palindrome](#problem-125)
- [189. Rotate Array](#problem-189)
- [202. Happy Number](#problem-202)
- [205. Isomorphic Strings](#problem-205)
- [217. Contains Duplicate](#problem-217)
- [219. Contains Duplicate Ii](#problem-219)
- [242. Valid Anagram](#problem-242)
- [283. Move Zeroes](#problem-283)
- [290. Word Pattern](#problem-290)
- [344. Reverse String](#problem-344)
- [349. Intersection Of Two Arrays](#problem-349)
- [383. Ransom Note](#problem-383)
- [387. First Unique Character In A String](#problem-387)
- [451. Sort Characters By Frequency](#problem-451)
- [509. Fibonacci Number](#problem-509)
- [557. Reverse Words In A String Iii](#problem-557)
- [575. Distribute Candies](#problem-575)
- [704. Binary Search](#problem-704)
- [705. Design Hashset](#problem-705)
- [771. Jewels And Stones](#problem-771)
- [804. Unique Morse Code Words](#problem-804)
- [1108. Defanging An Ip Address](#problem-1108)
- [1207. Unique Number Of Occurrences](#problem-1207)
- [1486. Xor Operation In An Array](#problem-1486)
- [1678. Goal Parser Interpretation](#problem-1678)
- [1768. Merge Strings Alternately](#problem-1768)
- [1920. Build Array From Permutation](#problem-1920)
- [1929. Concatenation Of Array](#problem-1929)
- [3884. First Matching Character From Both Ends](#problem-3884)

<a name="problem-1"></a>

### 1. Two Sum

[Problem](https://leetcode.com/problems/two-sum/)

```java
class Solution 
{
    public int[] twoSum(int[] nums, int target) 
    {
        int n=nums.length;
        for(int i=0;i<n-1;i++)
        {
            
            for(int j=i+1;j<n;j++)
            {
                
                if(nums[i]+nums[j]==target)
                {
                   return new int[]{i,j};
                }
            }
        }   
        return new int[]{};
    }
}
```

<a name="problem-20"></a>

### 20. Valid Parentheses

[Problem](https://leetcode.com/problems/valid-parentheses/)

```java
class Solution {
    public boolean isValid(String s) 
    {
        boolean found=true;
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch=='(' || ch=='{' || ch=='[')
            {
                st.push(ch);
            }
            else
            {
                if(st.isEmpty())
                {
                    return false;
                }

                char k=st.pop();
                if(ch==')' && k!='(' )
                {
                    return false;
                }
                if( ch==']' && k!='[' )
                {
                    return false;
                }
                if(ch=='}' && k!='{')
                {
                     return false;
                }
            } 
        }
        return st.isEmpty();
    }
}
```

<a name="problem-26"></a>

### 26. Remove Duplicates From Sorted Array

[Problem](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)

```java
class Solution {
    public int removeDuplicates(int[] nums) 
    {
        int i=0;
        
        for(int j=1;j<nums.length;j++)
        {
            if(nums[i]!=nums[j])
            {
                i++;
                nums[i]=nums[j];
            }
        }
        return i+1;
    }
}
```

<a name="problem-49"></a>

### 49. Group Anagrams

[Problem](https://leetcode.com/problems/group-anagrams/)

```java
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) 
    {
        Map<String,List<String>> map=new HashMap<>();
        for(String word: strs)
        {
            char arr[]=word.toCharArray();
            Arrays.sort(arr);
            String key=new String(arr);

            if(map.containsKey(key))
            {
                map.get(key).add(word);
            }
            else
            {
                List<String> list=new ArrayList<>();
                list.add(word);
                map.put(key,list);
            }
        }
        return new ArrayList<>(map.values());
        
    }
}
```

<a name="problem-121"></a>

### 121. Best Time To Buy And Sell Stock

[Problem](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/)

```java
class Solution {
    public int maxProfit(int[] prices) 
    {
       int buy=Integer.MAX_VALUE;
        int profit=0;
        for(int i=0;i<prices.length;i++)
        {
            if(prices[i]<buy)
            {
                buy=prices[i];
            }
            int cprofit=prices[i]-buy;
            if(cprofit>profit)
            {
                profit=cprofit;
            }
        }
        return profit;
        
    }
}
```

<a name="problem-125"></a>

### 125. Valid Palindrome

[Problem](https://leetcode.com/problems/valid-palindrome/)

```java
class Solution {
    public boolean isPalindrome(String s) 
    {
        s=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        int end=s.length()-1;
        for(int i=0;i<end;i++)
        {
            if(s.charAt(i) != s.charAt(end))
            {
                return false;
            }
            end--;
        }
        return true;
        
    }
}
```

<a name="problem-189"></a>

### 189. Rotate Array

[Problem](https://leetcode.com/problems/rotate-array/)

```java
class Solution 
{

    static void rotates(int nums[],int left,int right)
    {
        // left=0;
        // right=nums.length-1;
        while(left<right)
        {
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;
        }
        // for(int n:nums)
        // {
        //     System.out.print(n+" ");
        // }
    }
    public void rotate(int[] nums, int k) 
    {
        int g=nums.length;
        if(g==0) return;
        k%=g;
        rotates(nums,0,g-1);
        rotates(nums,0,k-1);
        rotates(nums,k,g-1);
        
    }
}
```

<a name="problem-202"></a>

### 202. Happy Number

[Problem](https://leetcode.com/problems/happy-number/)

```java
class Solution {
    public boolean isHappy(int n) 
    {
        Set<Integer> set=new HashSet<>();
        while(n != 1)
        {
            if(set.contains(n))
            {
                return false;
            }
            set.add(n);

           
            int sum=0;
            while(n>0)
            {
                int r=n%10;
                sum+=r*r;
                n/=10;
            }
            n=sum;
        }
       
            return true;
        
        
        
    }
}
```

<a name="problem-205"></a>

### 205. Isomorphic Strings

[Problem](https://leetcode.com/problems/isomorphic-strings/)

```java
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
```

<a name="problem-217"></a>

### 217. Contains Duplicate

[Problem](https://leetcode.com/problems/contains-duplicate/)

```java
class Solution {
    public boolean containsDuplicate(int[] nums) 
    {
        // Map<Integer,Integer> map=new HashMap<>();
        // for(int i=0;i<nums.length;i++)
        // {
        //     if(map.containsKey(nums[i]))
        //     {
        //         return true;
        //     }
        //     map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        // }
        Set<Integer> set = new HashSet<>();

        for(int num : nums) {
            if(!set.add(num)) {
                return true;
            }
        }
        
        return false;
    }
}
```

<a name="problem-219"></a>

### 219. Contains Duplicate Ii

[Problem](https://leetcode.com/problems/contains-duplicate-ii/)

```java
class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) 
    {
        
         HashSet<Integer> set = new HashSet<>();

        for(int i = 0; i < nums.length; i++) {

            if(i > k) {
                set.remove(nums[i-k-1]);
            }

            if(set.contains(nums[i])) {
                return true;
            }

            set.add(nums[i]);
        }

        return false;
        
    }
}
```

<a name="problem-242"></a>

### 242. Valid Anagram

[Problem](https://leetcode.com/problems/valid-anagram/)

```java
class Solution {
    public boolean isAnagram(String s, String t) 
    {
        if(s.length() !=t.length())
        {
            return false;
        }
        Map<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<t.length();i++)
        {
            char ch=t.charAt(i);
            if(!map.containsKey(ch))
            {
                return false;
            }
            map.put(ch,map.getOrDefault(ch,0)-1);
        }
        for(Map.Entry<Character,Integer> entry: map.entrySet())
        {
            
            if(entry.getValue()>0)
            {
                return false;
            }
        }
        return true;

        
    }
}
```

<a name="problem-283"></a>

### 283. Move Zeroes

[Problem](https://leetcode.com/problems/move-zeroes/)

```java
class Solution {
    public void moveZeroes(int[] nums) 
    {
       
        int c=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]!=0)
            {
                int t=nums[i];
                nums[i]=nums[c];
                nums[c]=t;
                c++;
            }
        }
        
       
    }
}
```

<a name="problem-290"></a>

### 290. Word Pattern

[Problem](https://leetcode.com/problems/word-pattern/)

```java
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
```

<a name="problem-344"></a>

### 344. Reverse String

[Problem](https://leetcode.com/problems/reverse-string/)

```java
class Solution 
{
    public void reverseString(char[] s) 
    {
        int end=s.length-1;;
        for(int i=0;i<s.length;i++)
        {
            if(i>end)
            {
                break;
            }
            char t=s[i];
            s[i]=s[end];
            s[end]=t;
            end--;
        }
        for(int i=0;i<s.length;i++)
        {
            System.out.print(s[i]);
        }
        
    }
}
```

<a name="problem-349"></a>

### 349. Intersection Of Two Arrays

[Problem](https://leetcode.com/problems/intersection-of-two-arrays/)

```java
class Solution 
{
    public int[] intersection(int[] nums1, int[] nums2) 
    {
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<nums1.length;i++)
        {
            set.add(nums1[i]);
        }
        Set<Integer> result = new HashSet<>();
        for(int i=0;i<nums2.length;i++)
        {
            if(set.contains(nums2[i]))
            {
                result.add(nums2[i]);
            }
        }

        int[] arr = new int[result.size()];
        int i=0;
        for(int num:result)
        {
            arr[i]=num;
            i++;
        }   
        return arr;
    }
}
```

<a name="problem-383"></a>

### 383. Ransom Note

[Problem](https://leetcode.com/problems/ransom-note/)

```java
class Solution {
    public boolean canConstruct(String ransomNote, String magazine) 
    {
        Map<Character,Integer> map=new HashMap<>();
        for(int i=0;i<magazine.length();i++)
        {
            char ch=magazine.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<ransomNote.length();i++)
        {
            char ch=ransomNote.charAt(i);
            int update=map.getOrDefault(ch,0)-1;
            if(update<0)
            {
                return false;
            }
            map.put(ch,update);
        }
        
        return true;
        
    }
}
```

<a name="problem-387"></a>

### 387. First Unique Character In A String

[Problem](https://leetcode.com/problems/first-unique-character-in-a-string/)

```java
class Solution {
    public int firstUniqChar(String s) 
    {
        s=s.toLowerCase();
        for(int i=0;i<s.length();i++)
        {
            int oc=0;
            for(int j=0;j<s.length();j++)
            {
                if(s.charAt(i)==s.charAt(j))
                {
                    oc++;
                    if(oc>1)
                    break;
                }
            }
            if(oc==1)
            {
                return i;
            }
        }
        return -1;
        
    }
}
```

<a name="problem-451"></a>

### 451. Sort Characters By Frequency

[Problem](https://leetcode.com/problems/sort-characters-by-frequency/)

```java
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
```

<a name="problem-509"></a>

### 509. Fibonacci Number

[Problem](https://leetcode.com/problems/fibonacci-number/)

```java
class Solution {
    public int fib(int n) 
    {
        int a=0,b=1,cd=0;
        while(cd<n)
        {
            int c=a+b;
            a=b;
            b=c;
            cd++;
        }  
        return a; 
    }

}
```

<a name="problem-557"></a>

### 557. Reverse Words In A String Iii

[Problem](https://leetcode.com/problems/reverse-words-in-a-string-iii/)

```java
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
```

<a name="problem-575"></a>

### 575. Distribute Candies

[Problem](https://leetcode.com/problems/distribute-candies/)

```java
class Solution 
{
    public int distributeCandies(int[] candyType) 
    {
        int half=candyType.length/2;
        Set<Integer> set=new HashSet<>();
        for(int num: candyType)
        {
            set.add(num);
        }
        if(set.size()>half)
        {
            return half;
        }
        return set.size();
        
    }
}
```

<a name="problem-704"></a>

### 704. Binary Search

[Problem](https://leetcode.com/problems/binary-search/)

```java
class Solution {
    public int search(int[] nums, int target) 
    {
       // Arrays.sort(nums);
        int s=0;
        int e=nums.length-1;
        while(s<=e)
        {
            int m=s+(e-s)/2;
            if(nums[m]==target)
            {
                return m;
            }
            else if(nums[m]<target)
            {
                s=m+1;
            }
            else
            {
                e=m-1;
            }
        }
        return -1; 
    }
}
```

<a name="problem-705"></a>

### 705. Design Hashset

[Problem](https://leetcode.com/problems/design-hashset/)

```java
class MyHashSet {

    ArrayList<Integer> list = new ArrayList<>();
    public MyHashSet() 
    {
        
    }
    
    public void add(int key) 
    {
    if(!list.contains(key))
    {
        list.add(key);
    }
     
    }
    
    public void remove(int key) 
    {
        list.remove(Integer.valueOf(key));
        
        
    }
    
    public boolean contains(int key) 
    {
         return list.contains(key);
        
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */
```

<a name="problem-771"></a>

### 771. Jewels And Stones

[Problem](https://leetcode.com/problems/jewels-and-stones/)

```java
class Solution {
    public int numJewelsInStones(String jewels, String stones) 
    {
        int c=0;
        for(int i=0;i<jewels.length();i++)
        {
            char ch=jewels.charAt(i);
            for(int j=0;j<stones.length();j++)
            {
                if(ch==stones.charAt(j))
                {
                    c++;
                }
            }
        }
        return c;
        
    }
}
```

<a name="problem-804"></a>

### 804. Unique Morse Code Words

[Problem](https://leetcode.com/problems/unique-morse-code-words/)

```java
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
```

<a name="problem-1108"></a>

### 1108. Defanging An Ip Address

[Problem](https://leetcode.com/problems/defanging-an-ip-address/)

```java
class Solution {
    public String defangIPaddr(String address) 
    {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<address.length();i++)
        {
            char ch=address.charAt(i);
            if(ch=='.')
            {
                sb.append("[.]");
            }
            else
            {
                sb.append(ch);
            }
        }
        return sb.toString();
        
    }
}
```

<a name="problem-1207"></a>

### 1207. Unique Number Of Occurrences

[Problem](https://leetcode.com/problems/unique-number-of-occurrences/)

```java
class Solution {
    public boolean uniqueOccurrences(int[] arr) 
    {
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++)
        {
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        Set<Integer> set=new HashSet<>();
        for(int v: map.values())
        {
            if(!set.add(v))
            {
                return false;
            }
        }
        return true;
        
    }
}
```

<a name="problem-1486"></a>

### 1486. Xor Operation In An Array

[Problem](https://leetcode.com/problems/xor-operation-in-an-array/)

```java
class Solution {
    public int xorOperation(int n, int start) {
        int res=0;
        int num[]=new int [n];
        for(int i=0;i<n;i++)
        {
            num[i]=start+2*i;
        }
        for(int i=0;i<n;i++)
        {
            res=res^num[i];
        }
        return res;

        
    }
}
```

<a name="problem-1678"></a>

### 1678. Goal Parser Interpretation

[Problem](https://leetcode.com/problems/goal-parser-interpretation/)

```java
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
```

<a name="problem-1768"></a>

### 1768. Merge Strings Alternately

[Problem](https://leetcode.com/problems/merge-strings-alternately/)

```java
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
```

<a name="problem-1920"></a>

### 1920. Build Array From Permutation

[Problem](https://leetcode.com/problems/build-array-from-permutation/)

```java
class Solution {
    public int[] buildArray(int[] nums) 
    {
        int ans[]=new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            ans[i]=nums[nums[i]];
        }
        return ans;
    }
}
```

<a name="problem-1929"></a>

### 1929. Concatenation Of Array

[Problem](https://leetcode.com/problems/concatenation-of-array/)

```java
class Solution {
    public int[] getConcatenation(int[] nums) 
    {
        int k=nums.length;
        int n[]=new int[k+k];
        int l=0;
        for(int i=0;i<k*2;i++)
        {
            n[i]=nums[l++];
            if(i==k-1)
            {
                l=0;
            }
        }
        return n;
        
    }
}
```

<a name="problem-3884"></a>

### 3884. First Matching Character From Both Ends

[Problem](https://leetcode.com/problems/first-matching-character-from-both-ends/)

```java
class Solution {
    public int firstMatchingIndex(String s) 
    {
        int left=0;
        int right=s.length()-1;
        while(left<right)
        {
            if(s.charAt(left)==s.charAt(right))
            {
                return left;
            }
            left++;
            right--;
        }
        if(left==right)
        {
            return left;
        }
        return -1;    
    }
}
```
