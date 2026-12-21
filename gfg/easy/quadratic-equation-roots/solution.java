class Solution 
{
    public ArrayList<Integer> quadraticRoots(int a, int b, int c) 
    {
        // code here
        ArrayList<Integer> list = new ArrayList<>();
        int d = b * b - 4 * a * c;
        if(d < 0)
        {
            list.add(-1);
            return list;
        }
        double x1 = (-b + Math.sqrt(d)) / (2 * a);
        double x2 = (-b - Math.sqrt(d)) / (2 * a);
        
        int f1 = (int) Math.floor(x1);
        int f2 = (int) Math.floor(x2);
        
        if(f1 >= f2)
        {
            list.add(f1);
            list.add(f2);
        }
        else
        {
            list.add(f2);
            list.add(f1);
        }
        return list;
    }
}