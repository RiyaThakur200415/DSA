class Solution 
{
    static String mapping[] = {"" , "" , "abc" , "def" , "ghi" , "jkl" , "mno" , "pqrs" , "tuv" , "wxyz"};

    public List<String> letterCombinations(String digits) 
    {
        List<String> res = new ArrayList<>();

        if(digits.length() == 0) return res;

        helper_fn(0 , digits , new StringBuilder() , res);
        return res;
    }

    static void helper_fn(int idx , String digits , StringBuilder temp , List<String> res)
    {
        //Base Case
        if(idx == digits.length())
        {
            res.add(temp.toString());
            return;
        }

        char ch = digits.charAt(idx);
        String str = mapping[ch - '0'];

        for(char c : str.toCharArray())
        {
            temp.append(c);
            helper_fn(idx + 1 , digits , temp , res);
            temp.deleteCharAt(temp.length() - 1);
        }
    }
}