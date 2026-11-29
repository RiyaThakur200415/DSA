class Solution 
{
    public List<List<String>> partition(String s) 
    {
        List<List<String>> res = new ArrayList<>();
        List<String> path = new ArrayList<>();
        helper_fn(0 , s , path , res);
        return res;
    }

    static void helper_fn(int idx , String s , List<String> path , List<List<String>> res)
    {
        //Base Case
        if(idx == s.length())
        {
            res.add(new ArrayList<>(path));
            return;
        }

        for(int i = idx ; i < s.length() ; i++)
        {
            if(isPalindrone(s , idx , i))
            {
                path.add(s.substring(idx , i + 1));
                helper_fn(i + 1 , s , path , res);
                path.remove(path.size() - 1);
            }
        }
    }

    static boolean isPalindrone(String word , int start , int end)
    {
        while(start <= end)
        {
            if(word.charAt(start) != word.charAt(end))
            {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}