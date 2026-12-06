class Solution 
{
    public String removeKdigits(String num, int k) 
    {
        int n = num.length();
        if(n == k) return "0"; //Base Case
        Stack<Character> st = new Stack<>();

        for(int i = 0 ; i < n ; i++)
        {
            char ch = num.charAt(i);
            while(!st.isEmpty() && k > 0 && st.peek() > ch)
            {
                st.pop();
                k--;
            }
            st.push(ch);
        }

        while(k > 0 && !st.isEmpty())
        {
            st.pop();
            k--;
        }

        StringBuilder res = new StringBuilder();

        while(!st.isEmpty())
        {
            res.append(st.pop());
        }

        res.reverse();

        int idx = 0;

        while(idx < res.length() && res.charAt(idx) == '0')
        {
            idx++;
        }

        if(idx == res.length())
        {
            return "0";
        }
        return res.substring(idx).toString();
    }
}