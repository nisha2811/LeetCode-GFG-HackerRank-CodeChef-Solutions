interface Payment
{
    double pay(double amount);
}

class CreditCard implements Payment 
{
    // code here
    public double pay(double amount)
    {
        return amount + (amount * 0.02);
    }
}

class UPI implements Payment 
{
    // code here
    public double pay(double amount)
    {
        return amount;
    }
}