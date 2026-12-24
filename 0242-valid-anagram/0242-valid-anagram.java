class Solution {
    public boolean isAnagram(String s, String t) 
    {
        if(s.length()!=t.length())
        {
            return false;
        }
        HashMap<Character,Integer> count = new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            char x = s.charAt(i);
            if(count.containsKey(x))
            {
                count.replace(x,count.get(x)+1);
                continue;
            }
            count.put(x,1);
        }

        for(int i=0;i<t.length();i++)
        {
           char y = t.charAt(i);
            if(count.get(y)==null || count.get(y)==0)
            {
                return false;
            }
            count.replace(y,count.get(y)-1);
        }
        return true;
    }
}