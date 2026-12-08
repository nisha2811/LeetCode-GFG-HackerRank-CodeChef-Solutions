class Solution 
{
    public void calculate(int a, int b, int optr)
    {
        // code here
        int result = 0;
        switch(optr)
        {
            case 1 : result = a + b;
                    System.out.print(result);
                    break;
            case 2 : result = a - b;
                    System.out.print(result);
                    break;
            case 3 : result = a * b;
                    System.out.print(result);
                    break;
            default : System.out.print("Invalid Input");
                    break;
        }
    }
}