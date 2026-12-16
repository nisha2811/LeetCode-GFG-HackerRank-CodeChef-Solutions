class Solution 
{
    public int lengthOfLastWord(String s) 
    {
        // ArrayList<String> list = new ArrayList<>(Arrays.asList(s.split("\\s+")));
        // int result = list.get(list.size()-1).length();
        // return result;

        s = s.trim();
        int length = 0;
        for(int i = s.length() - 1; i >= 0; i--)
        {
            if(s.charAt(i) != ' ')
            {
                length++;
            }
            else if (length > 0)
            {
                break;
            }
        }
        return length;
    }
}