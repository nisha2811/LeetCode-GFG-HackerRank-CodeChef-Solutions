class Person 
{
    protected String name;
    protected int age;

    public void setPersonDetails(String n, int a) 
    {
        name = n;
        age = a;
    }
}

class Employee extends Person 
{
    // Add setEmpId() method here
    public int empId;
    
    public void setEmpId(int empId)
    {
        this.empId = empId;
    }
}

class Manager extends Employee 
{
    // Add setTeamSize() and display() methods here
    int teamSize;
    
    void setTeamSize(int teamSize)
    {
        this.teamSize = teamSize;
    }
    
    public void display()
    {
        System.out.println(name + " " + age + " " + empId + " " + teamSize); 
    }
}