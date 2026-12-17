class Solution
{
    public ArrayList<Integer> factorial(int n) 
    {
        // code here
        BigInteger result = BigInteger.ONE;
        for(int i = 2; i <= n; i++)
        {
            result = result.multiply(BigInteger.valueOf(i));
        }
        
        ArrayList<Integer> list = new ArrayList<>();
        for(char c : result.toString().toCharArray())
        {
            list.add(c - '0');
        }
        return list;
    }
}