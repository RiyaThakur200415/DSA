class Solution 
{
    public String removeKdigits(String num, int k) 
    {
        int n = num.length();
        Stack<Character> st = new Stack<>();

        if(k == n) return "0";   //Base Case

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

        while(!st.isEmpty() && k > 0)
        {
            st.pop();
            k--;
        }

        StringBuilder res = new StringBuilder();

        while(!st.isEmpty())
        {
            char val = st.pop();
            res.append(val);
        }

        res.reverse();

        int size = res.length();

        int idx = 0;
        while(idx < size && res.charAt(idx) == '0')
        {
            idx++;
        }

        if(idx == size)
        {
            return "0";
        }

        return res.substring(idx).toString();   
    }
}