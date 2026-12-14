class BankAccount
{
    // Code Here
    int id;
    int balance;
    static int totalDeposits = 0;
    
    BankAccount(int id) {
        // Code Here
        this.id = id;
        this.balance = 0;
       
    }

    void deposit(int amount) 
    {
        // Code Here
        this.balance = this.balance + amount;
        totalDeposits = totalDeposits + amount;
    }

    int getBalance() 
    {
        // Code Here
        return balance;
    }

    static int getTotalDeposits() 
    {
        // Code Here
        return totalDeposits;
    }
}