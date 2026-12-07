class Solution 
{
    public boolean isPalindrome(int x)
    {
        /* ------ Convert to String ------*/
        String s = String.valueOf(x);
        int left = 0; 
        int right = s.length() - 1;
        while(left < right)
        {
            if(s.charAt(left++) != s.charAt(right--))
            {
                return false;
            }
        }
        return true;


        // if (x < 0 || (x % 10 == 0 && x != 0))
        // {
        //     return false;
        // }
        // int reverse = 0;
        // while(x > reverse)
        // {
        //     reverse = reverse * 10 + x % 10;
        //     x /= 10;
        // }
        // return (x == reverse || x == reverse / 10);


        /* ------ USING STRING BUILDER ------ */
        // String s = String.valueOf(x);
        // String reverse = new StringBuilder(s).reverse().toString();
        // return s.equals(reverse);
    }
}