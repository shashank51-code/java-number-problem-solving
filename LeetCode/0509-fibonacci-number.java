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
