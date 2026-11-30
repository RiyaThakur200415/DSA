
class Solution 
{
    public List<String> addOperators(String num, int target) 
    {
        List<String> res = new ArrayList<>();

        helper_fn(num, target, 0, new StringBuilder(), 0, 0, res);

        return res;
    }

    static void helper_fn(String s, int target, int idx,
                          StringBuilder temp, long eval,
                          long residual, List<String> res)
    {
        if(idx == s.length())
        {
            if(eval == target)
                res.add(temp.toString());

            return;
        }

        long num = 0;

        for(int i = idx; i < s.length(); i++)
        {
            if(i > idx && s.charAt(idx) == '0')
                break;

            num = num * 10 + s.charAt(i) - '0';

            int len = temp.length();

            // First operand
            if(idx == 0)
            {
                temp.append(s.substring(idx, i + 1));

                helper_fn(s, target, i + 1, temp,
                          num, num, res);
            }
            else
            {
                String part = s.substring(idx, i + 1);

                // Addition
                temp.append("+").append(part);

                helper_fn(s, target, i + 1, temp,
                          eval + num, num, res);

                temp.setLength(len);

                // Subtraction
                temp.append("-").append(part);

                helper_fn(s, target, i + 1, temp,
                          eval - num, -num, res);

                temp.setLength(len);

                // Multiplication
                temp.append("*").append(part);

                helper_fn(s, target, i + 1, temp,
                          eval - residual + residual * num,
                          residual * num, res);
            }

            // Backtracking
            temp.setLength(len);
        }
    }
}

