# LeetCode accepted solutions

My complete Java collection from accepted LeetCode submissions as of December 23, 2026: **61 distinct problems**. One original submission per problem, copied without changing the solution. Each snippet is intended to run independently in LeetCode, which may provide implicit imports or model classes.

[LeetCode profile](https://leetcode.com/u/wYZbCc4XjG/)

## Java solutions (61)

- [1. Two Sum](#problem-1)
- [20. Valid Parentheses](#problem-20)
- [26. Remove Duplicates From Sorted Array](#problem-26)
- [35. Search Insert Position](#problem-35)
- [49. Group Anagrams](#problem-49)
- [58. Length Of Last Word](#problem-58)
- [121. Best Time To Buy And Sell Stock](#problem-121)
- [125. Valid Palindrome](#problem-125)
- [136. Single Number](#problem-136)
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
- [520. Detect Capital](#problem-520)
- [557. Reverse Words In A String Iii](#problem-557)
- [575. Distribute Candies](#problem-575)
- [704. Binary Search](#problem-704)
- [705. Design Hashset](#problem-705)
- [709. To Lower Case](#problem-709)
- [771. Jewels And Stones](#problem-771)
- [804. Unique Morse Code Words](#problem-804)
- [832. Flipping An Image](#problem-832)
- [867. Transpose Matrix](#problem-867)
- [1108. Defanging An Ip Address](#problem-1108)
- [1160. Find Words That Can Be Formed By Characters](#problem-1160)
- [1207. Unique Number Of Occurrences](#problem-1207)
- [1295. Find Numbers With Even Number Of Digits](#problem-1295)
- [1313. Decompress Run Length Encoded List](#problem-1313)
- [1365. How Many Numbers Are Smaller Than The Current Number](#problem-1365)
- [1389. Create Target Array In The Given Order](#problem-1389)
- [1431. Kids With The Greatest Number Of Candies](#problem-1431)
- [1470. Shuffle The Array](#problem-1470)
- [1480. Running Sum Of 1d Array](#problem-1480)
- [1486. Xor Operation In An Array](#problem-1486)
- [1512. Number Of Good Pairs](#problem-1512)
- [1572. Matrix Diagonal Sum](#problem-1572)
- [1672. Richest Customer Wealth](#problem-1672)
- [1678. Goal Parser Interpretation](#problem-1678)
- [1768. Merge Strings Alternately](#problem-1768)
- [1844. Replace All Digits With Characters](#problem-1844)
- [1920. Build Array From Permutation](#problem-1920)
- [1929. Concatenation Of Array](#problem-1929)
- [1941. Check If All Characters Have Equal Number Of Occurrences](#problem-1941)
- [1945. Sum Of Digits Of String After Convert](#problem-1945)
- [2011. Final Value Of Variable After Performing Operations](#problem-2011)
- [2114. Maximum Number Of Words Found In Sentences](#problem-2114)
- [2243. Calculate Digit Sum Of A String](#problem-2243)
- [2455. Average Value Of Even Numbers That Are Divisible By Three](#problem-2455)
- [2535. Difference Between Element Sum And Digit Sum Of An Array](#problem-2535)
- [2729. Check If The Number Is Fascinating](#problem-2729)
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

<a name="problem-35"></a>

### 35. Search Insert Position

[Problem](https://leetcode.com/problems/search-insert-position/)

```java
class Solution {
    public int searchInsert(int[] nums, int t) 
    {
     for(int i=0;i<nums.length;i++)
     {
        if(t<=nums[i])
        return i;
     }
     return nums.length;   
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

<a name="problem-58"></a>

### 58. Length Of Last Word

[Problem](https://leetcode.com/problems/length-of-last-word/)

```java
class Solution {
    public int lengthOfLastWord(String s) 
    {
        String a[]=s.split(" ");
        int in=a.length;
        String b=a[in-1];
        return b.length();
        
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

<a name="problem-136"></a>

### 136. Single Number

[Problem](https://leetcode.com/problems/single-number/)

```java
class Solution {
    public int singleNumber(int[] nums) 
    {
        int v=0;
        for(int i=0;i<nums.length;i++)
        {
            int oc=0;
            for(int j=0;j<nums.length;j++)
            {
                if(nums[i]==nums[j])
                {
                    oc++;
                }
            }
            if(oc==1)
            {
                v=nums[i];
            }
        }
        return v;
        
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

<a name="problem-520"></a>

### 520. Detect Capital

[Problem](https://leetcode.com/problems/detect-capital/)

```java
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

<a name="problem-709"></a>

### 709. To Lower Case

[Problem](https://leetcode.com/problems/to-lower-case/)

```java
class Solution {
    public String toLowerCase(String s) 
    {
        return s.toLowerCase();
        
    }
}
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

<a name="problem-832"></a>

### 832. Flipping An Image

[Problem](https://leetcode.com/problems/flipping-an-image/)

```java
class Solution {
    public int[][] flipAndInvertImage(int[][] image) 
    {
        int arr[][]=new int[image.length][image[0].length];
        for(int i=0;i<image.length;i++)
        {
            int k=0;
            for(int j=image[i].length-1;j>=0;j--)
            {
                arr[i][k++]=image[i][j];
            }
        }
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                if(arr[i][j]==1)
                {
                    arr[i][j]=0;
                }
                else if(arr[i][j]==0)
                {
                    arr[i][j]=1;
                }
            }
        }
        return arr;

        
    }
}
```

<a name="problem-867"></a>

### 867. Transpose Matrix

[Problem](https://leetcode.com/problems/transpose-matrix/)

```java
class Solution {
    public int[][] transpose(int[][] matrix) 
    {
        int r=matrix.length;
        int c=matrix[0].length;
        int nums[][]=new int[c][r];
        for(int i=0;i<matrix.length;i++)
        {
            for(int j=0;j<matrix[i].length;j++)
            {
                nums[j][i]=matrix[i][j];
            }
        }
        return nums;
        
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

<a name="problem-1160"></a>

### 1160. Find Words That Can Be Formed By Characters

[Problem](https://leetcode.com/problems/find-words-that-can-be-formed-by-characters/)

```java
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

<a name="problem-1295"></a>

### 1295. Find Numbers With Even Number Of Digits

[Problem](https://leetcode.com/problems/find-numbers-with-even-number-of-digits/)

```java
class Solution {
    public int findNumbers(int[] nums) 
    {
        int c=0;
        for(int i=0;i<nums.length;i++)
        {
            int b=nums[i];
            int cd=0;
            while(b>0)
            {
                b/=10;
                cd++;
            }
            if(cd%2==0)
            {
                c++;
            }

        }
        return c;
        
    }
}
```

<a name="problem-1313"></a>

### 1313. Decompress Run Length Encoded List

[Problem](https://leetcode.com/problems/decompress-run-length-encoded-list/)

```java
class Solution {
    public int[] decompressRLElist(int[] nums) 
    {
        int c=0;
        for(int i=0;i<nums.length;i++)
        {
            if(i%2==0)
            {
                c+=nums[i];
            }
        }
        int arr[]=new int[c];
        int k=0;
        for(int i=0;i<nums.length;i+=2)
        {
            int f=nums[i];
            int v=nums[i+1];
            for(int j=0;j<f;j++)
            {
                arr[k++]=v;
            }
        }
        return arr;
        
    }
}
```

<a name="problem-1365"></a>

### 1365. How Many Numbers Are Smaller Than The Current Number

[Problem](https://leetcode.com/problems/how-many-numbers-are-smaller-than-the-current-number/)

```java
class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) 
    {
        int arr[]=new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            int c=0;
            for(int j=0;j<nums.length;j++)
            {
                if(j != i && nums[j]<nums[i])
                {
                    c++;
                }
            }
            arr[i]=c;
        }
        return arr;
        
    }
}
```

<a name="problem-1389"></a>

### 1389. Create Target Array In The Given Order

[Problem](https://leetcode.com/problems/create-target-array-in-the-given-order/)

```java
class Solution {
    public int[] createTargetArray(int[] nums, int[] index) 
    {
        ArrayList<Integer> al=new ArrayList<>();
        for(int i=0;i<nums.length;i++)
        {
            int in=index[i];
            al.add(in,nums[i]);
        }
        int tar[]=new int[al.size()];
        for(int i=0;i<tar.length;i++)
        {
            tar[i]=al.get(i);
        } 

        return tar;
    }
}
```

<a name="problem-1431"></a>

### 1431. Kids With The Greatest Number Of Candies

[Problem](https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/)

```java
class Solution 
{
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) 
    {
        ArrayList<Boolean> al=new ArrayList<>();
        int max=0;
        for(int i=0;i<candies.length;i++)
        {
            if(candies[i]>max)
            {
                max=candies[i];
            }   
        }

        for(int i=0;i<candies.length;i++)
        {
            //int sum=0;
            if(candies[i]+extraCandies>=max)
            {
                al.add(true);
            }
            else
            {
                al.add(false);
            }
        }
        return al;
    }
}
```

<a name="problem-1470"></a>

### 1470. Shuffle The Array

[Problem](https://leetcode.com/problems/shuffle-the-array/)

```java
class Solution {
    public int[] shuffle(int[] nums, int n) 
    {
        int arr[]=new int[nums.length];
        int j=0;
        for(int i=0;i<n;i++)
        {
            
                arr[j++]=nums[i];
           
                arr[j++]=nums[n+i];
           
        }
        return arr;
        
    }
}
```

<a name="problem-1480"></a>

### 1480. Running Sum Of 1d Array

[Problem](https://leetcode.com/problems/running-sum-of-1d-array/)

```java
class Solution {
    public int[] runningSum(int[] nums) 
    {
        int sum=0;
        int arr[]=new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            sum+=nums[i];
            arr[i]=sum;
        }
        return arr;
        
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

<a name="problem-1512"></a>

### 1512. Number Of Good Pairs

[Problem](https://leetcode.com/problems/number-of-good-pairs/)

```java
class Solution {
    public int numIdenticalPairs(int[] nums) 
    {
        int c=0;
        for(int i=0;i<nums.length;i++)
        {
            for(int j=0;j<nums.length;j++)
            {
                if(nums[i]==nums[j] && i<j)
                {
                    c++;
                }
            }
        }
        return c;
        
    }
}
```

<a name="problem-1572"></a>

### 1572. Matrix Diagonal Sum

[Problem](https://leetcode.com/problems/matrix-diagonal-sum/)

```java
class Solution {
    public int diagonalSum(int[][] mat) 
    {
        int sum=0;
        for(int i=0;i<mat.length;i++)
        {
            int f=mat[i].length;
            for(int j=0;j<mat[i].length;j++)
            {
                if(i==j)
                {
                    sum+=mat[i][j];
                }
                else if(j==f-i-1)
                {
                    sum+=mat[i][j];
                }
            }
        }
        return sum;
        
    }
}
```

<a name="problem-1672"></a>

### 1672. Richest Customer Wealth

[Problem](https://leetcode.com/problems/richest-customer-wealth/)

```java
class Solution {
    public int maximumWealth(int[][] accounts) 
    {
        int sum=0;
        for(int i=0;i<accounts.length;i++)
        {
            int sum2=0;
            for(int j=0;j<accounts[i].length;j++)
            {
                sum2+=accounts[i][j];
            }
            if(sum2>sum)
            {
                sum=sum2;
            }
        }
        return sum;
        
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

<a name="problem-1844"></a>

### 1844. Replace All Digits With Characters

[Problem](https://leetcode.com/problems/replace-all-digits-with-characters/)

```java
class Solution {
    public String replaceDigits(String s) {
        String res="";
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(Character.isDigit(ch))
            {
                int v=Character.getNumericValue(ch);
                int as=s.charAt(i-1)+v;
                char cg=(char)as;
                res+=cg;
            }
            else
            {
                res+=ch;
            }
        }
        return res;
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

<a name="problem-1941"></a>

### 1941. Check If All Characters Have Equal Number Of Occurrences

[Problem](https://leetcode.com/problems/check-if-all-characters-have-equal-number-of-occurrences/)

```java
class Solution {
    public boolean areOccurrencesEqual(String s) {
        for(int i=0;i<s.length()-1;i++)
        {
            char ch=s.charAt(i);
            int oc=0;
            for(int j=0;j<s.length();j++)
            {
                char chs=s.charAt(j);
                if(ch==chs)
                {
                    oc++;
                }
            }
            
            int gh=0;
            char chs=s.charAt(i+1);
            for(int j=0;j<s.length();j++)
            {
                char chj=s.charAt(j);
                if(chs==chj)
                {
                    gh++;
                }
            }
            if(gh==oc)
            {
                continue;
            }
            else
            {
                return false;
            }
        }
        return true;
    }
}
```

<a name="problem-1945"></a>

### 1945. Sum Of Digits Of String After Convert

[Problem](https://leetcode.com/problems/sum-of-digits-of-string-after-convert/)

```java
class Solution {
    public int getLucky(String s, int k) {
        int sum=0;
        String h="";
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            int v=ch-96;
            h+=v;
        }
        while(k>0)
        {
            sum=0;
            for(int i=0;i<h.length();i++)
            {
                char ch=h.charAt(i);
                int v=Integer.parseInt(ch+"");
                sum+=v;
            }
            h=sum+"";
            k--;
        }
        return sum;
    }
}
```

<a name="problem-2011"></a>

### 2011. Final Value Of Variable After Performing Operations

[Problem](https://leetcode.com/problems/final-value-of-variable-after-performing-operations/)

```java
class Solution {
    public int finalValueAfterOperations(String[] operations) 
    {
        int sum=0;
        for(int i=0;i<operations.length;i++)
        {
            String s=operations[i];
            if(s.contains('-'+""))
            {
                sum=sum-1;
            }
            else if(s.contains('+'+""))
            {
                sum=sum+1;
            }
        }
        return sum;
        
    }
}
```

<a name="problem-2114"></a>

### 2114. Maximum Number Of Words Found In Sentences

[Problem](https://leetcode.com/problems/maximum-number-of-words-found-in-sentences/)

```java
class Solution 
{
    public int mostWordsFound(String[] sentences) 
    {
        int c=0;
        for(int i=0;i<sentences.length;i++)
        {
            String s[]=sentences[i].split(" ");
            if(s.length>c)
            {
                c=s.length;
            }
        }
        return c;

        
    }
}
```

<a name="problem-2243"></a>

### 2243. Calculate Digit Sum Of A String

[Problem](https://leetcode.com/problems/calculate-digit-sum-of-a-string/)

```java
class Solution {
    public String digitSum(String s, int k) 
    {
        if(s.length()<=k)
        {
            return s;
        }
        String sum2="";
        for(int i=0;i<s.length();i+=k)
        {
            int end=i+k;
            if(end>s.length())
            {
                end=s.length();
            }
            String sub=s.substring(i,end);
            int sum=0;
            for(int j=0;j<sub.length();j++)
            {
                char ch=sub.charAt(j);
                int v=Integer.parseInt(ch+"");
                sum+=v;
            }
            sum2+=sum;
            
        }
        if(sum2.length()>k)
        {
            return digitSum(sum2,k);
        }
        return sum2;
    }
}
```

<a name="problem-2455"></a>

### 2455. Average Value Of Even Numbers That Are Divisible By Three

[Problem](https://leetcode.com/problems/average-value-of-even-numbers-that-are-divisible-by-three/)

```java
class Solution {
    public int averageValue(int[] nums) 
    {
        int sum=0;
        int c=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]%3==0 && nums[i]%2==0)
            {
                sum+=nums[i];
                c++;
            }
        }
        if(c==0) return 0;

        return (int)sum/c;
        
    }
}
```

<a name="problem-2535"></a>

### 2535. Difference Between Element Sum And Digit Sum Of An Array

[Problem](https://leetcode.com/problems/difference-between-element-sum-and-digit-sum-of-an-array/)

```java
class Solution {
    public int differenceOfSum(int[] nums) 
    {
        int sum1=0;
        int sum2=0;
        for(int i=0;i<nums.length;i++)
        {
            sum1+=nums[i];
            int v=nums[i];
            while(v>0)
            {
                int d=v%10;
                sum2+=d;
                v/=10;
            }
        }

        return sum1-sum2;
        
    }
}
```

<a name="problem-2729"></a>

### 2729. Check If The Number Is Fascinating

[Problem](https://leetcode.com/problems/check-if-the-number-is-fascinating/)

```java
class Solution {
    public boolean isFascinating(int n) 
    {
        String s=n+"";
        int n1=2*n;
        s+=n1;
        int n2=3*n;
        s+=n2;
        if(s.contains('0'+""))
        {
            return false;
        }
        if(s.length()==9)
        {
            int c=0;
            for(int i=1;i<=9;i++)
            {
                String v=i+"";
                char ch=s.charAt(i-1);
                if(s.contains(i+""))
                {
                    c++;
                }
            }
            if(c==9)
            {
                return true;
            }

        }
        return false;

        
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
