import java.util.Scanner;

class GFG 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // code here
        for(int i = 2; n > i/2; i+=2)
        {
            System.out.print(i + " ");
        }
        System.out.print(n*2);

        sc.close();
    }
}