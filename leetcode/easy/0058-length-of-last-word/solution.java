class Solution 
{
    public int lengthOfLastWord(String s) 
    {
        ArrayList<String> list = new ArrayList<>(Arrays.asList(s.split("\\s+")));
        int result = list.get(list.size()-1).length();
        return result;
    }
}