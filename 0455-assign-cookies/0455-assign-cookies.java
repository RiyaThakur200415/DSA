class Solution 
{
    public int findContentChildren(int[] g, int[] s) 
    {
        Arrays.sort(g);
        Arrays.sort(s);

        int len1 = g.length;
        int len2 = s.length;

        int p1 = 0;
        int p2 = 0;
        int cnt = 0;

        if(len1 == 0 || len2 == 0) return 0;

        while(p1 < len1 && p2 < len2)
        {
            if(g[p1] <= s[p2])
            {
                cnt++;
                p1++;
                p2++;
            }
            else
            {
                p2++;
            }
        }
        return cnt;
    }
}